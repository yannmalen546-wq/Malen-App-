<!DOCTYPE html>
<html lang="km">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
  <meta name="theme-color" content="#0f766e">
  <title>ម៉ាឡែន - កត់ត្រាការងារដ្រូន & បំណុល</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Kantumruy+Pro:wght@300;400;500;600;700&display=swap" rel="stylesheet">
  <style>
    :root {
      --primary: #0f766e;
      --primary-dark: #115e59;
      --primary-light: #ccfbf1;
      --bg: #f1f5f9;
      --card: #ffffff;
      --text: #0f172a;
      --muted: #64748b;
      --danger: #dc2626;
      --danger-bg: #fee2e2;
      --success: #16a34a;
      --success-bg: #dcfce7;
      --warning: #d97706;
      --warning-bg: #fef3c7;
      --border: #e2e8f0;
      --radius: 16px;
    }
    * { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Kantumruy Pro', sans-serif; -webkit-tap-highlight-color: transparent; }
    body { background: var(--bg); color: var(--text); padding-bottom: 104px; }
    .container { max-width: 600px; margin: 0 auto; padding: 12px; }

    /* Header */
    header {
      background: linear-gradient(135deg, #0f766e, #0d9488);
      color: white;
      padding: 16px 14px 18px;
      border-bottom-left-radius: 22px;
      border-bottom-right-radius: 22px;
      box-shadow: 0 4px 14px rgba(15, 118, 110, 0.25);
      position: sticky;
      top: 0;
      z-index: 40;
    }
    .header-top { display: flex; justify-content: space-between; align-items: center; gap: 10px; }
    .brand h1 { font-size: 1.08rem; font-weight: 700; line-height: 1.3; }
    .brand p { font-size: 0.74rem; opacity: 0.9; margin-top: 2px; }
    .header-actions { display: flex; gap: 8px; }
    .icon-btn {
      background: rgba(255,255,255,0.2); border: none; color: white;
      width: 38px; height: 38px; border-radius: 12px; font-size: 1.15rem;
      display: flex; align-items: center; justify-content: center; cursor: pointer;
    }
    .header-add-btn {
      background: #ffffff; color: var(--primary-dark); border: none;
      height: 38px; padding: 0 12px; border-radius: 12px; font-size: 0.9rem; font-weight: 700;
      display: inline-flex; align-items: center; gap: 4px; cursor: pointer;
      box-shadow: 0 2px 6px rgba(0,0,0,0.12);
    }
    .autosave-bar {
      margin-top: 10px;
      background: rgba(255,255,255,0.16);
      border-radius: 10px;
      padding: 6px 10px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      font-size: 0.74rem;
    }
    .backup-quick-btn {
      background: white; color: var(--primary-dark); border: none;
      padding: 4px 10px; border-radius: 8px; font-weight: 600; font-size: 0.72rem; cursor: pointer;
    }

    /* Filter Tabs */
    .filter-row {
      display: grid; grid-template-columns: repeat(3, 1fr); gap: 6px;
      background: white; padding: 5px; border-radius: 14px; margin: 12px 0;
      border: 1px solid var(--border);
    }
    .filter-btn {
      border: none; background: transparent; padding: 8px 4px; border-radius: 10px;
      font-size: 0.82rem; font-weight: 600; color: var(--muted); cursor: pointer;
    }
    .filter-btn.active { background: var(--primary); color: white; }

    /* Summary Cards */
    .summary-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; margin-bottom: 12px; }
    .sum-card {
      background: var(--card); padding: 12px; border-radius: var(--radius);
      border: 1px solid var(--border); box-shadow: 0 1px 3px rgba(0,0,0,0.04);
    }
    .sum-card.full { grid-column: 1 / -1; background: linear-gradient(135deg, #ecfdf5, #d1fae5); border-color: #a7f3d0; display: flex; justify-content: space-between; align-items: center; }
    .sum-label { font-size: 0.75rem; color: var(--muted); font-weight: 500; }
    .sum-value { font-size: 1.15rem; font-weight: 700; margin-top: 2px; }
    .text-primary { color: var(--primary); }
    .text-danger { color: var(--danger); }
    .text-success { color: var(--success); }

    /* Date & Search */
    .controls-row { display: flex; gap: 8px; margin-bottom: 12px; }
    .input, select, textarea {
      width: 100%; padding: 10px 12px; border: 1.5px solid var(--border);
      border-radius: 12px; font-size: 0.9rem; background: white; color: var(--text); outline: none;
    }
    .input:focus, select:focus, textarea:focus { border-color: var(--primary); }

    /* Section Tabs */
    .nav-tabs { display: grid; grid-template-columns: 1fr 1fr; gap: 8px; margin-bottom: 12px; }
    .nav-tab {
      padding: 10px; border-radius: 12px; border: 1.5px solid var(--border);
      background: white; font-weight: 600; font-size: 0.88rem; color: var(--muted); cursor: pointer;
    }
    .nav-tab.active { border-color: var(--primary); background: var(--primary-light); color: var(--primary-dark); }

    /* Cards */
    .item-card {
      background: white; border-radius: var(--radius); padding: 13px;
      margin-bottom: 10px; border: 1px solid var(--border);
      box-shadow: 0 1px 4px rgba(0,0,0,0.04);
    }
    .card-head { display: flex; justify-content: space-between; align-items: flex-start; gap: 8px; }
    .head-right { display: flex; align-items: center; gap: 6px; }
    .cust-name { font-size: 1.02rem; font-weight: 700; color: var(--text); }
    .cust-meta { font-size: 0.76rem; color: var(--muted); margin-top: 3px; line-height: 1.45; }
    .detail-pills { display: flex; flex-wrap: wrap; gap: 5px; margin-top: 7px; }
    .pill {
      background: #f1f5f9; color: #334155; font-size: 0.71rem; font-weight: 600;
      padding: 2px 8px; border-radius: 8px;
    }
    .note-line {
      margin-top: 7px; font-size: 0.76rem; color: #475569;
      background: #f8fafc; border-left: 3px solid var(--primary); padding: 5px 8px; border-radius: 6px;
    }

    .badge {
      padding: 3px 9px; border-radius: 20px; font-size: 0.72rem; font-weight: 700; white-space: nowrap;
    }
    .badge-debt { background: var(--danger-bg); color: var(--danger); }
    .badge-paid { background: var(--success-bg); color: var(--success); }
    .badge-partial { background: var(--warning-bg); color: var(--warning); }

    .quick-plus-btn {
      width: 30px; height: 30px; border-radius: 10px; border: 1.5px solid var(--primary);
      background: var(--primary-light); color: var(--primary-dark); font-size: 1.1rem; font-weight: 700;
      display: inline-flex; align-items: center; justify-content: center; cursor: pointer;
    }
    .quick-plus-btn:active { transform: scale(0.94); }

    .card-stats {
      display: grid; grid-template-columns: repeat(3, 1fr); gap: 6px;
      background: #f8fafc; padding: 8px; border-radius: 12px; margin: 10px 0; text-align: center;
    }
    .stat-box span { display: block; font-size: 0.7rem; color: var(--muted); }
    .stat-box strong { font-size: 0.84rem; font-weight: 700; }

    .card-actions { display: flex; flex-wrap: wrap; gap: 6px; margin-top: 8px; }
    .btn {
      border: none; border-radius: 10px; padding: 8px 12px; font-size: 0.8rem;
      font-weight: 600; cursor: pointer; display: inline-flex; align-items: center; justify-content: center; gap: 4px;
    }
    .btn-primary { background: var(--primary); color: white; }
    .btn-success { background: var(--success); color: white; }
    .btn-outline { background: #f1f5f9; color: var(--text); }
    .btn-danger { background: var(--danger-bg); color: var(--danger); }
    .btn-sm { padding: 6px 10px; font-size: 0.76rem; }
    .flex-1 { flex: 1; }

    /* History list inside detail modal */
    .history-entry {
      border: 1px solid var(--border); border-radius: 12px; padding: 10px;
      margin-bottom: 8px; background: #f8fafc;
    }
    .history-top { display: flex; justify-content: space-between; align-items: center; gap: 6px; font-size: 0.82rem; font-weight: 700; }

    /* Bottom Action Bar + Prominent Floating Plus */
    .fab-bar {
      position: fixed; bottom: 0; left: 0; right: 0;
      background: rgba(255,255,255,0.96); backdrop-filter: blur(8px);
      border-top: 1px solid var(--border);
      padding: 10px 14px calc(10px + env(safe-area-inset-bottom));
      display: flex; justify-content: center; z-index: 45;
      box-shadow: 0 -4px 16px rgba(15,23,42,0.08);
    }
    .fab-inner { width: 100%; max-width: 600px; display: flex; align-items: center; gap: 10px; }
    .fab-sub {
      flex: 1; background: #f1f5f9; color: var(--text); border: 1.5px solid var(--border);
      border-radius: 16px; padding: 11px 12px; font-size: 0.84rem; font-weight: 700; cursor: pointer;
      display: flex; align-items: center; justify-content: center; gap: 6px;
    }
    .fab-plus {
      width: 62px; height: 54px; border-radius: 18px; border: none;
      background: linear-gradient(135deg, #0f766e, #0d9488); color: white;
      font-size: 1.9rem; font-weight: 700; line-height: 1; cursor: pointer;
      display: flex; align-items: center; justify-content: center;
      box-shadow: 0 6px 18px rgba(15, 118, 110, 0.38);
      transition: transform 0.12s ease;
    }
    .fab-plus:active { transform: scale(0.92); }

    /* Modals */
    .modal-backdrop {
      position: fixed; inset: 0; background: rgba(15,23,42,0.55);
      display: none; align-items: flex-end; justify-content: center; z-index: 100;
    }
    .modal-backdrop.open { display: flex; }
    .modal {
      background: white; width: 100%; max-width: 600px; max-height: 92vh;
      overflow-y: auto; border-top-left-radius: 24px; border-top-right-radius: 24px;
      padding: 18px 16px 26px; animation: slideUp 0.2s ease-out;
    }
    @keyframes slideUp { from { transform: translateY(100%); } to { transform: translateY(0); } }
    .modal-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 14px; }
    .modal-head h2 { font-size: 1.05rem; font-weight: 700; }
    .close-btn { border: none; background: #f1f5f9; width: 32px; height: 32px; border-radius: 50%; font-size: 1.1rem; cursor: pointer; }

    .form-group { margin-bottom: 12px; }
    .form-group label { display: block; font-size: 0.8rem; font-weight: 600; margin-bottom: 5px; color: #334155; }

    /* Hectare Stepper & Chips */
    .stepper { display: flex; align-items: center; gap: 8px; }
    .step-btn {
      width: 48px; height: 44px; border-radius: 12px; border: 1.5px solid var(--primary);
      background: var(--primary-light); color: var(--primary-dark); font-weight: 700; font-size: 0.95rem; cursor: pointer;
    }
    .chip-row { display: flex; flex-wrap: wrap; gap: 6px; margin-top: 8px; }
    .chip {
      border: 1px solid var(--border); background: #f8fafc; color: var(--text);
      padding: 6px 11px; border-radius: 20px; font-size: 0.78rem; font-weight: 600; cursor: pointer;
    }
    .chip.active, .chip:active { background: var(--primary); color: white; border-color: var(--primary); }

    /* Rate Cards */
    .rate-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 8px; }
    .rate-card {
      border: 2px solid var(--border); border-radius: 14px; padding: 10px 6px;
      text-align: center; cursor: pointer; background: white;
    }
    .rate-card.active { border-color: var(--primary); background: var(--primary-light); }
    .rate-card strong { display: block; font-size: 0.9rem; color: var(--primary-dark); }
    .rate-card span { font-size: 0.7rem; color: var(--muted); }

    .total-preview {
      background: #f0fdfa; border: 1.5px solid #99f6e4; border-radius: 14px;
      padding: 12px; display: flex; justify-content: space-between; align-items: center; margin: 12px 0;
    }
    .total-preview strong { font-size: 1.2rem; color: var(--primary-dark); }

    .toast {
      position: fixed; top: 18px; left: 50%; transform: translateX(-50%);
      background: #0f172a; color: white; padding: 10px 18px; border-radius: 30px;
      font-size: 0.82rem; font-weight: 600; z-index: 200; display: none; box-shadow: 0 4px 12px rgba(0,0,0,0.2);
    }
    .empty { text-align: center; padding: 36px 16px; color: var(--muted); font-size: 0.9rem; }
  </style>
</head>
<body>

<div id="toast" class="toast"></div>

<header>
  <div class="header-top">
    <div class="brand">
      <h1>ម៉ាឡែន - កត់ត្រាការងារដ្រូន & បំណុល</h1>
      <p>គណនាហិកតា 40,000៛ & 35,000៛ (Offline Auto-Save)</p>
    </div>
    <div class="header-actions">
      <button class="header-add-btn" onclick="openSprayModal()" title="កត់ត្រាថ្មី">＋ កត់</button>
      <button class="icon-btn" onclick="openSettings()" title="ការកំណត់ & Backup">⚙️</button>
    </div>
  </div>
  <div class="autosave-bar">
    <span id="saveStatus">✅ បានរក្សាទុកស្វ័យប្រវត្តិក្នុងទូរស័ព្ទ</span>
    <button class="backup-quick-btn" onclick="exportBackup()">💾 Backup</button>
  </div>
</header>

<div class="container">
  <!-- Filter Period -->
  <div class="filter-row">
    <button class="filter-btn active" data-period="day" onclick="setPeriod('day')">ប្រចាំថ្ងៃ</button>
    <button class="filter-btn" data-period="month" onclick="setPeriod('month')">ប្រចាំខែ</button>
    <button class="filter-btn" data-period="all" onclick="setPeriod('all')">សរុបទាំងអស់</button>
  </div>

  <!-- Date & Search -->
  <div class="controls-row">
    <input type="date" id="filterDate" class="input" style="max-width: 155px;" onchange="renderAll()">
    <input type="month" id="filterMonth" class="input" style="max-width: 155px; display:none;" onchange="renderAll()">
    <input type="text" id="searchInput" class="input" placeholder="🔍 ស្វែងរកឈ្មោះអតិថិជន..." oninput="renderAll()">
  </div>

  <!-- Summary Dashboard -->
  <div class="summary-grid">
    <div class="sum-card full">
      <div>
        <div class="sum-label">ផ្ទៃដីបាញ់សរុប</div>
        <div class="sum-value text-primary" id="sumHectares">0 ហិកតា</div>
      </div>
      <div style="text-align:right;">
        <div class="sum-label">ទឹកប្រាក់សរុប</div>
        <div class="sum-value text-primary" id="sumTotal">0 ៛</div>
      </div>
    </div>
    <div class="sum-card">
      <div class="sum-label">បានទទួល/សងរួច</div>
      <div class="sum-value text-success" id="sumPaid">0 ៛</div>
    </div>
    <div class="sum-card">
      <div class="sum-label">នៅជំពាក់សរុប</div>
      <div class="sum-value text-danger" id="sumDebt">0 ៛</div>
    </div>
  </div>

  <!-- View Tabs -->
  <div class="nav-tabs">
    <button class="nav-tab active" id="tabCustomers" onclick="switchTab('customers')">👥 បញ្ជីអតិថិជន (បំណុល)</button>
    <button class="nav-tab" id="tabRecords" onclick="switchTab('records')">📋 ប្រវត្តិកត់ត្រា</button>
  </div>

  <div id="listContainer"></div>
</div>

<!-- Bottom Action Bar with Big Floating + -->
<div class="fab-bar">
  <div class="fab-inner">
    <button class="fab-sub" onclick="switchTab('customers')">👥 អតិថិជន</button>
    <button class="fab-plus" onclick="openSprayModal()" aria-label="កត់ត្រាបាញ់ថ្នាំថ្មី" title="កត់ត្រាបាញ់ថ្នាំថ្មី">＋</button>
    <button class="fab-sub" onclick="switchTab('records')">📋 ប្រវត្តិ</button>
  </div>
</div>

<!-- Spray Entry Modal -->
<div class="modal-backdrop" id="sprayModal">
  <div class="modal">
    <div class="modal-head">
      <h2 id="sprayModalTitle">➕ កត់ត្រាការបាញ់ថ្នាំ</h2>
      <button class="close-btn" onclick="closeModal('sprayModal')">✕</button>
    </div>
    <input type="hidden" id="editRecordId">

    <div class="form-group">
      <label>ឈ្មោះអតិថិជន *</label>
      <input type="text" id="custName" class="input" list="customerList" placeholder="បញ្ចូល ឬជ្រើសឈ្មោះអតិថិជន">
      <datalist id="customerList"></datalist>
    </div>

    <div class="form-group">
      <label>ថ្ងៃ ខែ ឆ្នាំ *</label>
      <input type="date" id="recordDate" class="input">
    </div>

    <div class="form-group">
      <label>ចំនួនហិកតា *</label>
      <div class="stepper">
        <button type="button" class="step-btn" onclick="stepHectare(-0.5)">-0.5</button>
        <input type="number" id="hectares" class="input" step="0.1" min="0.1" value="1" oninput="calcTotal()" style="text-align:center; font-weight:700; font-size:1.05rem;">
        <button type="button" class="step-btn" onclick="stepHectare(0.5)">+0.5</button>
      </div>
      <div class="chip-row">
        <button type="button" class="chip" onclick="setHectare(0.5)">0.5</button>
        <button type="button" class="chip" onclick="setHectare(1)">1</button>
        <button type="button" class="chip" onclick="setHectare(1.5)">1.5</button>
        <button type="button" class="chip" onclick="setHectare(2)">2</button>
        <button type="button" class="chip" onclick="setHectare(3)">3</button>
        <button type="button" class="chip" onclick="setHectare(5)">5</button>
        <button type="button" class="chip" onclick="setHectare(10)">10</button>
      </div>
    </div>

    <div class="form-group">
      <label>តម្លៃក្នុង 1 ហិកតា *</label>
      <div class="rate-grid">
        <div class="rate-card active" data-rate="40000" onclick="selectRate(40000)">
          <strong>40,000៛</strong>
          <span>តម្លៃស្តង់ដារ</span>
        </div>
        <div class="rate-card" data-rate="35000" onclick="selectRate(35000)">
          <strong>35,000៛</strong>
          <span>តម្លៃពិសេស</span>
        </div>
        <div class="rate-card" data-rate="custom" onclick="selectRate('custom')">
          <strong>ផ្ទាល់ខ្លួន</strong>
          <span>កំណត់តម្លៃ</span>
        </div>
      </div>
      <input type="number" id="customRate" class="input" placeholder="បញ្ចូលតម្លៃក្នុង 1 ហិកតា (រៀល)" style="margin-top:8px; display:none;" oninput="calcTotal()">
    </div>

    <div class="total-preview">
      <span>ទឹកប្រាក់សរុប</span>
      <strong id="previewTotal">40,000 ៛</strong>
    </div>

    <div class="form-group">
      <label>ស្ថានភាពទូទាត់</label>
      <select id="payStatus" class="input" onchange="togglePaidInput()">
        <option value="debt">ជំពាក់ទាំងអស់</option>
        <option value="paid">បង់រួចទាំងអស់</option>
        <option value="partial">បង់ខ្លះ (សងមួយផ្នែក)</option>
      </select>
    </div>

    <div class="form-group" id="paidAmountGroup" style="display:none;">
      <label>ចំនួនប្រាក់បានបង់/អោយ (រៀល)</label>
      <input type="number" id="paidAmount" class="input" min="0" value="0" oninput="calcTotal()">
      <div class="cust-meta" id="remainPreview" style="margin-top:4px; color:var(--danger); font-weight:600;"></div>
    </div>

    <div class="form-group">
      <label>កំណត់ចំណាំ (បើមាន)</label>
      <input type="text" id="recordNote" class="input" placeholder="ឧ. ស្រែជិតផ្លូវ, ថ្នាំបាញ់ស្មៅ...">
    </div>

    <button class="btn btn-primary" style="width:100%; padding:13px; font-size:0.96rem;" onclick="saveRecord()">💾 រក្សាទុកការកត់ត្រា</button>
  </div>
</div>

<!-- Customer Detail Modal -->
<div class="modal-backdrop" id="detailModal">
  <div class="modal">
    <div class="modal-head">
      <h2 id="detailTitle">👤 ព័ត៌មានលម្អិតអតិថិជន</h2>
      <button class="close-btn" onclick="closeModal('detailModal')">✕</button>
    </div>
    <div id="detailSummary" class="card-stats"></div>
    <div id="detailHistory"></div>
  </div>
</div>

<!-- Quick Payment Modal -->
<div class="modal-backdrop" id="payModal">
  <div class="modal">
    <div class="modal-head">
      <h2>💵 កត់ត្រាការសងប្រាក់</h2>
      <button class="close-btn" onclick="closeModal('payModal')">✕</button>
    </div>
    <input type="hidden" id="payCustName">
    <p id="payModalInfo" style="font-size:0.88rem; margin-bottom:12px; color:#334155;"></p>

    <div class="form-group">
      <label>ចំនួនប្រាក់សង (រៀល)</label>
      <input type="number" id="quickPayAmount" class="input" min="100" style="font-weight:700; font-size:1.05rem;">
      <div class="chip-row">
        <button type="button" class="chip" onclick="setQuickPay('all')">សងទាំងអស់</button>
        <button type="button" class="chip" onclick="setQuickPay(50000)">50,000៛</button>
        <button type="button" class="chip" onclick="setQuickPay(100000)">100,000៛</button>
        <button type="button" class="chip" onclick="setQuickPay(200000)">200,000៛</button>
      </div>
    </div>

    <button class="btn btn-success" style="width:100%; padding:13px; font-size:0.96rem;" onclick="confirmPayment()">✅ បញ្ជាក់ការសងលុយ</button>
  </div>
</div>

<!-- Settings & Backup Modal -->
<div class="modal-backdrop" id="settingsModal">
  <div class="modal">
    <div class="modal-head">
      <h2>⚙️ ការកំណត់ & Backup ទិន្នន័យ</h2>
      <button class="close-btn" onclick="closeModal('settingsModal')">✕</button>
    </div>
    <div class="form-group">
      <p style="font-size:0.82rem; color:var(--muted); margin-bottom:10px;">
        ទិន្នន័យទាំងអស់ត្រូវបានរក្សាទុកដោយស្វ័យប្រវត្តិក្នុងទូរស័ព្ទ។ សូមទាញយក Backup ទុកជាប្រចាំមុនលុប ឬប្តូរកម្មវិធី។
      </p>
      <button class="btn btn-primary" style="width:100%; padding:12px; margin-bottom:10px;" onclick="exportBackup()">💾 ទាញយកទិន្នន័យ (Export JSON)</button>
      <label class="btn btn-outline" style="width:100%; padding:12px; margin-bottom:10px;">
        📂 នាំចូលទិន្នន័យ (Import JSON)
        <input type="file" accept=".json" style="display:none;" onchange="importBackup(event)">
      </label>
      <button class="btn btn-danger" style="width:100%; padding:11px;" onclick="clearAllData()">🗑️ លុបទិន្នន័យទាំងអស់</button>
    </div>
  </div>
</div>

<script>
  const STORAGE_KEY = 'malen_drone_debt_records_v1';
  const LAST_RATE_KEY = 'malen_drone_last_rate_v1';
  let records = JSON.parse(localStorage.getItem(STORAGE_KEY) || '[]');
  let currentPeriod = 'day';
  let currentTab = 'customers';
  let selectedRate = Number(localStorage.getItem(LAST_RATE_KEY)) || 40000;
  let currentDebtBalance = 0;

  const today = new Date().toISOString().split('T')[0];
  document.getElementById('filterDate').value = today;
  document.getElementById('filterMonth').value = today.slice(0, 7);
  document.getElementById('recordDate').value = today;

  function fmtMoney(n) { return Math.round(Number(n) || 0).toLocaleString('en-US') + ' ៛'; }
  function fmtHa(n) { return Number(n || 0).toLocaleString('en-US', { maximumFractionDigits: 2 }) + ' ហិកតា'; }
  function escapeHtml(str) {
    return String(str || '').replace(/[&<>"']/g, m => ({ '&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;' }[m]));
  }

  function showToast(msg) {
    const t = document.getElementById('toast');
    t.textContent = msg;
    t.style.display = 'block';
    setTimeout(() => { t.style.display = 'none'; }, 2400);
  }

  function persist() {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(records));
    document.getElementById('saveStatus').textContent = '✅ បានរក្សាទុកស្វ័យប្រវត្តិ (' + new Date().toLocaleTimeString('km-KH', {hour:'2-digit', minute:'2-digit'}) + ')';
  }

  function openModal(id) { document.getElementById(id).classList.add('open'); }
  function closeModal(id) { document.getElementById(id).classList.remove('open'); }
  function openSettings() { openModal('settingsModal'); }

  function setPeriod(p) {
    currentPeriod = p;
    document.querySelectorAll('.filter-btn').forEach(b => b.classList.toggle('active', b.dataset.period === p));
    document.getElementById('filterDate').style.display = p === 'day' ? 'block' : 'none';
    document.getElementById('filterMonth').style.display = p === 'month' ? 'block' : 'none';
    renderAll();
  }

  function switchTab(tab) {
    currentTab = tab;
    document.getElementById('tabCustomers').classList.toggle('active', tab === 'customers');
    document.getElementById('tabRecords').classList.toggle('active', tab === 'records');
    renderAll();
  }

  function getFilteredRecords() {
    const q = document.getElementById('searchInput').value.trim().toLowerCase();
    const dayVal = document.getElementById('filterDate').value;
    const monthVal = document.getElementById('filterMonth').value;

    return records.filter(r => {
      const matchPeriod =
        currentPeriod === 'all' ? true :
        currentPeriod === 'day' ? r.date === dayVal :
        (r.date || '').startsWith(monthVal);
      const matchQuery = !q || (r.customer || '').toLowerCase().includes(q) || (r.note || '').toLowerCase().includes(q);
      return matchPeriod && matchQuery;
    });
  }

  function refreshCustomerDatalist() {
    const names = [...new Set(records.map(r => (r.customer || '').trim()).filter(Boolean))].sort();
    document.getElementById('customerList').innerHTML = names.map(n => `<option value="${escapeHtml(n)}">`).join('');
  }

  function openSprayModal(editId = null, presetCustomer = '') {
    document.getElementById('editRecordId').value = '';
    document.getElementById('sprayModalTitle').textContent = '➕ កត់ត្រាការបាញ់ថ្នាំ';
    document.getElementById('custName').value = presetCustomer;
    document.getElementById('recordDate').value = document.getElementById('filterDate').value || today;
    document.getElementById('hectares').value = 1;
    document.getElementById('customRate').value = '';
    document.getElementById('payStatus').value = 'debt';
    document.getElementById('paidAmount').value = 0;
    document.getElementById('recordNote').value = '';

    if (presetCustomer) {
      const lastCustRec = records.find(r => r.customer === presetCustomer);
      if (lastCustRec && lastCustRec.rate) {
        selectedRate = lastCustRec.rate === 40000 || lastCustRec.rate === 35000 ? lastCustRec.rate : 'custom';
        if (selectedRate === 'custom') document.getElementById('customRate').value = lastCustRec.rate;
      }
    }

    selectRate(selectedRate === 40000 || selectedRate === 35000 ? selectedRate : (selectedRate === 'custom' ? 'custom' : 40000));
    togglePaidInput();

    if (editId) {
      const rec = records.find(r => r.id === editId);
      if (!rec) return;
      document.getElementById('editRecordId').value = rec.id;
      document.getElementById('sprayModalTitle').textContent = '✏️ កែសម្រួលការកត់ត្រា';
      document.getElementById('custName').value = rec.customer;
      document.getElementById('recordDate').value = rec.date;
      document.getElementById('hectares').value = rec.hectares;
      document.getElementById('payStatus').value = rec.status;
      document.getElementById('paidAmount').value = rec.paidAmount || 0;
      document.getElementById('recordNote').value = rec.note || '';
      if (rec.rate === 40000 || rec.rate === 35000) {
        selectRate(rec.rate);
      } else {
        selectRate('custom');
        document.getElementById('customRate').value = rec.rate;
      }
      togglePaidInput();
    }
    calcTotal();
    openModal('sprayModal');
    setTimeout(() => {
      if (!presetCustomer && !editId) document.getElementById('custName').focus();
    }, 120);
  }

  function stepHectare(delta) {
    const inp = document.getElementById('hectares');
    const next = Math.max(0.1, (parseFloat(inp.value) || 0) + delta);
    inp.value = Math.round(next * 100) / 100;
    calcTotal();
  }

  function setHectare(val) {
    document.getElementById('hectares').value = val;
    calcTotal();
  }

  function selectRate(rate) {
    selectedRate = rate;
    document.querySelectorAll('.rate-card').forEach(c => c.classList.toggle('active', String(c.dataset.rate) === String(rate)));
    document.getElementById('customRate').style.display = rate === 'custom' ? 'block' : 'none';
    calcTotal();
  }

  function getActiveRate() {
    if (selectedRate === 'custom') return Math.max(0, Number(document.getElementById('customRate').value) || 0);
    return Number(selectedRate);
  }

  function togglePaidInput() {
    const st = document.getElementById('payStatus').value;
    document.getElementById('paidAmountGroup').style.display = st === 'partial' ? 'block' : 'none';
    calcTotal();
  }

  function calcTotal() {
    const ha = Math.max(0, Number(document.getElementById('hectares').value) || 0);
    const rate = getActiveRate();
    const total = Math.round(ha * rate);
    document.getElementById('previewTotal').textContent = fmtMoney(total);

    const st = document.getElementById('payStatus').value;
    if (st === 'partial') {
      const paid = Math.max(0, Number(document.getElementById('paidAmount').value) || 0);
      const remain = Math.max(0, total - paid);
      document.getElementById('remainPreview').textContent = 'នៅជំពាក់សម្រាប់ជើងនេះ: ' + fmtMoney(remain);
    }
    return total;
  }

  function saveRecord() {
    const customer = document.getElementById('custName').value.trim();
    const date = document.getElementById('recordDate').value;
    const hectares = Number(document.getElementById('hectares').value);
    const rate = getActiveRate();
    const status = document.getElementById('payStatus').value;
    const note = document.getElementById('recordNote').value.trim();
    const editId = document.getElementById('editRecordId').value;

    if (!customer) return showToast('⚠️ សូមបញ្ចូលឈ្មោះអតិថិជន');
    if (!date) return showToast('⚠️ សូមជ្រើសថ្ងៃ ខែ ឆ្នាំ');
    if (!(hectares > 0)) return showToast('⚠️ ចំនួនហិកតាត្រូវធំជាង 0');
    if (!(rate > 0)) return showToast('⚠️ សូមកំណត់តម្លៃក្នុង 1 ហិកតា');

    localStorage.setItem(LAST_RATE_KEY, String(rate));

    const total = Math.round(hectares * rate);
    let paidAmount = 0;
    if (status === 'paid') paidAmount = total;
    else if (status === 'partial') paidAmount = Math.min(total, Math.max(0, Number(document.getElementById('paidAmount').value) || 0));

    const payload = {
      id: editId || ('rec_' + Date.now() + '_' + Math.random().toString(36).slice(2, 6)),
      customer,
      date,
      hectares,
      rate,
      total,
      paidAmount,
      status: paidAmount >= total ? 'paid' : (paidAmount > 0 ? 'partial' : 'debt'),
      note,
      updatedAt: Date.now()
    };

    if (editId) {
      const idx = records.findIndex(r => r.id === editId);
      if (idx !== -1) records[idx] = payload;
    } else {
      records.unshift(payload);
    }

    persist();
    closeModal('sprayModal');
    renderAll();
    showToast(editId ? '✅ បានកែសម្រួលរួចរាល់' : '✅ បានកត់ត្រាថ្មីរួចរាល់');
  }

  function deleteRecord(id) {
    if (!confirm('តើអ្នកពិតជាចង់លុបកំណត់ត្រានេះមែនទេ?')) return;
    records = records.filter(r => r.id !== id);
    persist();
    renderAll();
    showToast('🗑️ បានលុបរួចរាល់');
  }

  function openPayModal(customerName) {
    const custRecords = records.filter(r => r.customer === customerName);
    const total = custRecords.reduce((s, r) => s + r.total, 0);
    const paid = custRecords.reduce((s, r) => s + (r.paidAmount || 0), 0);
    const debt = Math.max(0, total - paid);

    currentDebtBalance = debt;
    document.getElementById('payCustName').value = customerName;
    document.getElementById('payModalInfo').innerHTML =
      `អតិថិជន: <strong>${escapeHtml(customerName)}</strong><br>នៅជំពាក់សរុប: <strong class="text-danger">${fmtMoney(debt)}</strong>`;
    document.getElementById('quickPayAmount').value = debt || '';
    openModal('payModal');
  }

  function setQuickPay(val) {
    document.getElementById('quickPayAmount').value = val === 'all' ? currentDebtBalance : val;
  }

  function confirmPayment() {
    const customerName = document.getElementById('payCustName').value;
    let amount = Math.max(0, Number(document.getElementById('quickPayAmount').value) || 0);
    if (!(amount > 0)) return showToast('⚠️ សូមបញ្ចូលចំនួនប្រាក់សង');

    const custRecords = records
      .filter(r => r.customer === customerName)
      .sort((a, b) => (a.date || '').localeCompare(b.date || ''));

    for (const rec of custRecords) {
      if (amount <= 0) break;
      const remain = Math.max(0, rec.total - (rec.paidAmount || 0));
      if (remain > 0) {
        const payHere = Math.min(remain, amount);
        rec.paidAmount = (rec.paidAmount || 0) + payHere;
        rec.status = rec.paidAmount >= rec.total ? 'paid' : 'partial';
        rec.updatedAt = Date.now();
        amount -= payHere;
      }
    }

    persist();
    closeModal('payModal');
    renderAll();
    showToast('✅ បានកត់ត្រាការសងប្រាក់រួចរាល់');
  }

  function openCustomerDetail(customerName) {
    const list = records
      .filter(r => r.customer === customerName)
      .sort((a, b) => (b.date || '').localeCompare(a.date || ''));

    const totalHa = list.reduce((s, r) => s + r.hectares, 0);
    const totalAmt = list.reduce((s, r) => s + r.total, 0);
    const totalPaid = list.reduce((s, r) => s + (r.paidAmount || 0), 0);
    const totalDebt = Math.max(0, totalAmt - totalPaid);

    document.getElementById('detailTitle').textContent = `👤 ${customerName}`;
    document.getElementById('detailSummary').innerHTML = `
      <div class="stat-box"><span>ហិកតា/លើក</span><strong>${fmtHa(totalHa)} (${list.length}x)</strong></div>
      <div class="stat-box"><span>បានសង</span><strong class="text-success">${fmtMoney(totalPaid)}</strong></div>
      <div class="stat-box"><span>នៅជំពាក់</span><strong class="text-danger">${fmtMoney(totalDebt)}</strong></div>
    `;

    document.getElementById('detailHistory').innerHTML = list.map(r => {
      const rem = Math.max(0, r.total - (r.paidAmount || 0));
      const badge = rem === 0
        ? '<span class="badge badge-paid">បង់រួច</span>'
        : ((r.paidAmount || 0) > 0 ? '<span class="badge badge-partial">បង់ខ្លះ</span>' : '<span class="badge badge-debt">ជំពាក់</span>');
      return `
        <div class="history-entry">
          <div class="history-top">
            <span>📅 ${escapeHtml(r.date)} • ${fmtHa(r.hectares)} × ${Number(r.rate).toLocaleString()}៛</span>
            ${badge}
          </div>
          <div class="cust-meta">
            សរុប: <strong>${fmtMoney(r.total)}</strong> | បានបង់: <strong class="text-success">${fmtMoney(r.paidAmount || 0)}</strong> | ជំពាក់: <strong class="text-danger">${fmtMoney(rem)}</strong>
          </div>
          ${r.note ? `<div class="note-line">📝 ${escapeHtml(r.note)}</div>` : ''}
          <div class="card-actions">
            <button class="btn btn-outline btn-sm" onclick="closeModal('detailModal'); openSprayModal('${r.id}')">✏️ កែ</button>
            <button class="btn btn-danger btn-sm" onclick="deleteRecord('${r.id}'); openCustomerDetail('${escapeHtml(customerName).replace(/'/g, "\\'")}')">🗑️ លុប</button>
          </div>
        </div>
      `;
    }).join('');

    openModal('detailModal');
  }

  function renderAll() {
    refreshCustomerDatalist();
    const filtered = getFilteredRecords();

    const sumHa = filtered.reduce((s, r) => s + r.hectares, 0);
    const sumTotal = filtered.reduce((s, r) => s + r.total, 0);
    const sumPaid = filtered.reduce((s, r) => s + (r.paidAmount || 0), 0);
    const sumDebt = Math.max(0, sumTotal - sumPaid);

    document.getElementById('sumHectares').textContent = fmtHa(sumHa);
    document.getElementById('sumTotal').textContent = fmtMoney(sumTotal);
    document.getElementById('sumPaid').textContent = fmtMoney(sumPaid);
    document.getElementById('sumDebt').textContent = fmtMoney(sumDebt);

    const container = document.getElementById('listContainer');
    if (!filtered.length) {
      container.innerHTML = '<div class="empty">មិនមានកំណត់ត្រាសម្រាប់ការជ្រើសរើសនេះទេ។ ចុចប៊ូតុង <b>＋</b> ដើម្បីកត់ត្រា។</div>';
      return;
    }

    if (currentTab === 'customers') {
      const grouped = new Map();
      for (const r of filtered) {
        if (!grouped.has(r.customer)) {
          grouped.set(r.customer, {
            customer: r.customer,
            count: 0,
            hectares: 0,
            total: 0,
            paid: 0,
            lastDate: r.date,
            rates: new Set(),
            lastNote: ''
          });
        }
        const g = grouped.get(r.customer);
        g.count += 1;
        g.hectares += r.hectares;
        g.total += r.total;
        g.paid += (r.paidAmount || 0);
        if ((r.date || '') >= (g.lastDate || '')) {
          g.lastDate = r.date;
          if (r.note) g.lastNote = r.note;
        }
        g.rates.add(Number(r.rate).toLocaleString() + '៛');
      }

      const customers = [...grouped.values()].sort((a, b) => (b.total - b.paid) - (a.total - a.paid));
      container.innerHTML = customers.map(g => {
        const debt = Math.max(0, g.total - g.paid);
        const badge = debt === 0
          ? '<span class="badge badge-paid">បង់រួច</span>'
          : (g.paid > 0 ? '<span class="badge badge-partial">បង់ខ្លះ</span>' : '<span class="badge badge-debt">ជំពាក់</span>');
        const safeName = escapeHtml(g.customer).replace(/'/g, "\\'");

        return `
          <div class="item-card">
            <div class="card-head">
              <div>
                <div class="cust-name">${escapeHtml(g.customer)}</div>
                <div class="detail-pills">
                  <span class="pill">🔁 ${g.count} លើក</span>
                  <span class="pill">📅 ចុងក្រោយ: ${escapeHtml(g.lastDate || '-')}</span>
                  <span class="pill">💵 តម្លៃ: ${escapeHtml([...g.rates].join(', '))}</span>
                </div>
              </div>
              <div class="head-right">
                ${badge}
                <button class="quick-plus-btn" onclick="openSprayModal(null, '${safeName}')" title="បន្ថែមជើងបាញ់">＋</button>
              </div>
            </div>
            <div class="card-stats">
              <div class="stat-box"><span>ផ្ទៃដីសរុប</span><strong>${fmtHa(g.hectares)}</strong></div>
              <div class="stat-box"><span>បានសង</span><strong class="text-success">${fmtMoney(g.paid)}</strong></div>
              <div class="stat-box"><span>នៅជំពាក់</span><strong class="text-danger">${fmtMoney(debt)}</strong></div>
            </div>
            ${g.lastNote ? `<div class="note-line">📝 ចំណាំចុងក្រោយ: ${escapeHtml(g.lastNote)}</div>` : ''}
            <div class="card-actions">
              ${debt > 0 ? `<button class="btn btn-success btn-sm flex-1" onclick="openPayModal('${safeName}')">💵 កត់ការសង</button>` : ''}
              <button class="btn btn-outline btn-sm" onclick="openCustomerDetail('${safeName}')">📄 ប្រវត្តិលម្អិត</button>
            </div>
          </div>
        `;
      }).join('');
    } else {
      container.innerHTML = filtered.map(r => {
        const debt = Math.max(0, r.total - (r.paidAmount || 0));
        const badge = debt === 0
          ? '<span class="badge badge-paid">បង់រួច</span>'
          : ((r.paidAmount || 0) > 0 ? '<span class="badge badge-partial">បង់ខ្លះ</span>' : '<span class="badge badge-debt">ជំពាក់</span>');
        return `
          <div class="item-card">
            <div class="card-head">
              <div>
                <div class="cust-name">${escapeHtml(r.customer)}</div>
                <div class="cust-meta">📅 ${escapeHtml(r.date)} • ${fmtHa(r.hectares)} × ${Number(r.rate).toLocaleString()}៛</div>
              </div>
              ${badge}
            </div>
            <div class="card-stats">
              <div class="stat-box"><span>សរុប</span><strong>${fmtMoney(r.total)}</strong></div>
              <div class="stat-box"><span>បានបង់</span><strong class="text-success">${fmtMoney(r.paidAmount || 0)}</strong></div>
              <div class="stat-box"><span>នៅជំពាក់</span><strong class="text-danger">${fmtMoney(debt)}</strong></div>
            </div>
            ${r.note ? `<div class="note-line">📝 ${escapeHtml(r.note)}</div>` : ''}
            <div class="card-actions">
              <button class="btn btn-outline btn-sm flex-1" onclick="openSprayModal('${r.id}')">✏️ កែសម្រួល</button>
              <button class="btn btn-danger btn-sm" onclick="deleteRecord('${r.id}')">🗑️ លុប</button>
            </div>
          </div>
        `;
      }).join('');
    }
  }

  function exportBackup() {
    const blob = new Blob([JSON.stringify({ exportedAt: new Date().toISOString(), records }, null, 2)], { type: 'application/json' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `malen-drone-backup-${today}.json`;
    a.click();
    URL.revokeObjectURL(url);
    showToast('💾 បានទាញយក Backup រួចរាល់');
  }

  function importBackup(event) {
    const file = event.target.files[0];
    if (!file) return;
    const reader = new FileReader();
    reader.onload = () => {
      try {
        const data = JSON.parse(reader.result);
        const list = Array.isArray(data) ? data : data.records;
        if (!Array.isArray(list)) throw new Error('Invalid format');
        records = list;
        persist();
        closeModal('settingsModal');
        renderAll();
        showToast('📂 បាននាំចូលទិន្នន័យរួចរាល់');
      } catch {
        showToast('⚠️ ឯកសារ Backup មិនត្រឹមត្រូវ');
      }
    };
    reader.readAsText(file);
  }

  function clearAllData() {
    if (!confirm('តើអ្នកពិតជាចង់លុបទិន្នន័យទាំងអស់មែនទេ?')) return;
    records = [];
    persist();
    closeModal('settingsModal');
    renderAll();
    showToast('🗑️ បានលុបទិន្នន័យទាំងអស់');
  }

  renderAll();
</script>
</body>
</html>
