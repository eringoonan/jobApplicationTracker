const API = '/api/job-applications';
const ANALYTICS = '/api/analytics';

let currentPage = 0;
let totalPages = 0;

// ── Navigation ──────────────────────────────────────────────
function showPage(name) {
  document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
  document.querySelectorAll('nav button').forEach(b => b.classList.remove('active'));
  document.getElementById('page-' + name).classList.add('active');
  event.target.classList.add('active');

  if (name === 'dashboard') loadDashboard();
  if (name === 'applications') loadApplications();
}

// ── Dashboard ────────────────────────────────────────────────
async function loadDashboard() {
  const [interviewData, rejectionData, latest] = await Promise.all([
    fetch(`${ANALYTICS}/interviewRate`).then(r => r.json()),
    fetch(`${ANALYTICS}/rejectionRate`).then(r => r.json()),
    fetch(`${API}?page=0&size=10&sortBy=createdAt`).then(r => r.json())
  ]);

  document.getElementById('dash-total').textContent = interviewData.totalApplications;
  document.getElementById('dash-interview').textContent = pct(interviewData.interviewRate);
  document.getElementById('dash-rejection').textContent = pct(rejectionData.rejectionRate);

  // offer rate — derive from interview data total
  const offerRate = interviewData.totalApplications > 0
    ? await fetch(`${ANALYTICS}/interviewRate`).then(() => null) 
    : null;
  document.getElementById('dash-offer').textContent = '—';

  const tbody = document.getElementById('dash-recent');
  tbody.innerHTML = latest.content.map(a => `
    <tr>
      <td>${a.company}</td>
      <td>${a.role}</td>
      <td>${a.dateApplied}</td>
      <td><span class="badge ${a.status}">${fmt(a.status)}</span></td>
    </tr>
  `).join('');
}

// ── Applications list ────────────────────────────────────────
async function loadApplications() {
  currentPage = 0;
  await fetchApplications();
}

async function applyFilter() {
  currentPage = 0;
  await fetchApplications();
}

async function fetchApplications() {
  const status = document.getElementById('filter-status').value;
  const sortBy = document.getElementById('sort-by').value;
  const size   = document.getElementById('page-size').value;

  let url;
  if (status) {
    url = `${API}/status/${status}?page=${currentPage}&size=${size}`;
  } else {
    url = `${API}?page=${currentPage}&size=${size}&sortBy=${sortBy}`;
  }

  const data = await fetch(url).then(r => r.json());
  totalPages = data.totalPages;

  document.getElementById('page-info').textContent =
    `Page ${data.page + 1} of ${data.totalPages || 1}`;
  document.getElementById('btn-prev').disabled = data.page === 0;
  document.getElementById('btn-next').disabled = data.last;

  const tbody = document.getElementById('app-table');
  tbody.innerHTML = data.content.map(a => `
    <tr>
      <td>${a.company}</td>
      <td>${a.role}</td>
      <td>${a.location || '—'}</td>
      <td>${a.dateApplied}</td>
      <td>${a.salary || '—'}</td>
      <td><span class="badge ${a.status}">${fmt(a.status)}</span></td>
      <td class="notes-cell">${a.notes || '—'}</td>
      <td>
        <div class="row-actions">
          <button class="btn btn-secondary" onclick="openEdit(${a.id})">Edit</button>
          <button class="btn btn-danger"    onclick="deleteApp(${a.id})">Delete</button>
        </div>
      </td>
    </tr>
  `).join('');
}

function changePage(dir) {
  currentPage = Math.max(0, Math.min(totalPages - 1, currentPage + dir));
  fetchApplications();
}

// ── Add ──────────────────────────────────────────────────────
async function submitAdd() {
  const body = {
    company:         document.getElementById('add-company').value.trim(),
    role:            document.getElementById('add-role').value.trim(),
    dateApplied:     document.getElementById('add-date').value,
    status:          document.getElementById('add-status').value,
    location:        document.getElementById('add-location').value.trim() || null,
    salary:          document.getElementById('add-salary').value.trim()   || null,
    applicationLink: document.getElementById('add-link').value.trim()     || null,
    notes:           document.getElementById('add-notes').value.trim()    || null,
  };

  if (!body.company || !body.role || !body.dateApplied) {
    showMsg('add-msg', 'Company, Role and Date Applied are required.', 'error');
    return;
  }

  const res = await fetch(API, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  });

  if (res.ok) {
    showMsg('add-msg', 'Application saved!', 'success');
    ['add-company','add-role','add-date','add-location',
     'add-salary','add-link','add-notes'].forEach(id => {
      document.getElementById(id).value = '';
    });
    document.getElementById('add-status').value = 'IN_PROCESS';
  } else {
    showMsg('add-msg', 'Failed to save. Check your input.', 'error');
  }
}

// ── Edit modal ───────────────────────────────────────────────
async function openEdit(id) {
  const a = await fetch(`${API}/${id}`).then(r => r.json());
  document.getElementById('edit-id').value       = a.id;
  document.getElementById('edit-company').value  = a.company;
  document.getElementById('edit-role').value     = a.role;
  document.getElementById('edit-date').value     = a.dateApplied;
  document.getElementById('edit-status').value   = a.status;
  document.getElementById('edit-location').value = a.location  || '';
  document.getElementById('edit-salary').value   = a.salary    || '';
  document.getElementById('edit-link').value     = a.applicationLink || '';
  document.getElementById('edit-notes').value    = a.notes     || '';
  document.getElementById('edit-modal').classList.add('open');
}

function closeModal() {
  document.getElementById('edit-modal').classList.remove('open');
}

async function submitEdit() {
  const id   = document.getElementById('edit-id').value;
  const body = {
    company:         document.getElementById('edit-company').value.trim(),
    role:            document.getElementById('edit-role').value.trim(),
    dateApplied:     document.getElementById('edit-date').value,
    status:          document.getElementById('edit-status').value,
    location:        document.getElementById('edit-location').value.trim() || null,
    salary:          document.getElementById('edit-salary').value.trim()   || null,
    applicationLink: document.getElementById('edit-link').value.trim()     || null,
    notes:           document.getElementById('edit-notes').value.trim()    || null,
  };

  const res = await fetch(`${API}/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  });

  if (res.ok) {
    closeModal();
    fetchApplications();
  } else {
    alert('Update failed.');
  }
}

// ── Delete ───────────────────────────────────────────────────
async function deleteApp(id) {
  if (!confirm('Delete this application?')) return;
  const res = await fetch(`${API}/${id}`, { method: 'DELETE' });
  if (res.ok) {
    showMsg('app-msg', 'Application deleted.', 'success');
    fetchApplications();
  } else {
    showMsg('app-msg', 'Delete failed.', 'error');
  }
}

// ── Helpers ──────────────────────────────────────────────────
function pct(val) {
  if (val == null) return '—';
  return (val * 100).toFixed(1) + '%';
}

function fmt(status) {
  return status.replace(/_/g, ' ');
}

function showMsg(id, text, type) {
  const el = document.getElementById(id);
  el.className = `msg ${type}`;
  el.textContent = text;
  setTimeout(() => { el.textContent = ''; el.className = ''; }, 3000);
}

// ── Init ─────────────────────────────────────────────────────
loadDashboard();