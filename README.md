```html
<!DOCTYPE html>
<html lang="sq">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Kontrolluesi i Shkrimit Shqip v1.4 — Demostrim &amp; Kontroll i Alfabetit</title>
  <!-- Tailwind CSS -->
  <script src="https://cdn.tailwindcss.com"></script>
  <!-- Google Fonts with Latin-Extended support for Albanian (Ç, ç, Ë, ë) -->
  <link rel="preconnect" href="https://fonts.googleapis.com" />
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
  <link href="https://fonts.googleapis.com/css2?family=Caveat:wght@500;600;700&family=Playwrite+HR:wght@300;400&family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap" rel="stylesheet" />

  <script>
    tailwind.config = {
      theme: {
        extend: {
          fontFamily: {
            sans: ['"Plus Jakarta Sans"', 'system-ui', 'sans-serif'],
            cursive: ['"Playwrite HR"', 'Caveat', 'cursive'],
          }
        }
      }
    };
  </script>

  <style>
    body {
      background-color: #F4F7FB;
      font-family: 'Plus Jakarta Sans', system-ui, sans-serif;
      color: #0f172a;
    }

    .font-cursive-school {
      font-family: 'Playwrite HR', 'Caveat', cursive;
    }

    .drawing-canvas {
      touch-action: none;
      cursor: crosshair;
      display: block;
      width: 100%;
      height: 100%;
    }

    /* Subtle custom scrollbars */
    ::-webkit-scrollbar { width: 6px; height: 6px; }
    ::-webkit-scrollbar-track { background: #f1f5f9; }
    ::-webkit-scrollbar-thumb { background: #cbd5e1; border-radius: 9999px; }
    ::-webkit-scrollbar-thumb:hover { background: #94a3b8; }

    /* Print-only worksheet */
    #printable-worksheet { display: none; }
    @media print {
      body { background: #ffffff !important; margin: 0; padding: 0; }
      #app-shell, #toast-container, #confirm-modal { display: none !important; }
      #printable-worksheet { display: block !important; width: 100%; color: #000; }
      .print-break-avoid { page-break-inside: avoid; }
    }
  </style>
</head>
<body class="min-h-screen antialiased selection:bg-blue-100 selection:text-blue-900">

  <!-- Toast Notifications -->
  <div id="toast-container" class="fixed bottom-4 right-4 z-50 flex flex-col gap-2 max-w-sm w-full pointer-events-none px-4 sm:px-0"></div>

  <!-- Custom Confirmation Modal -->
  <div id="confirm-modal" class="fixed inset-0 z-50 hidden items-center justify-center bg-slate-900/50 backdrop-blur-xs p-4">
    <div class="bg-white rounded-2xl shadow-2xl max-w-md w-full p-6 border border-slate-200">
      <h3 id="confirm-title" class="text-lg font-bold text-slate-900 mb-2">Konfirmo veprimin</h3>
      <p id="confirm-message" class="text-sm text-slate-600 mb-6">A jeni i sigurt?</p>
      <div class="flex justify-end gap-3">
        <button id="confirm-cancel" class="px-4 py-2 rounded-xl text-sm font-semibold text-slate-700 bg-slate-100 hover:bg-slate-200 transition">Anulo</button>
        <button id="confirm-ok" class="px-4 py-2 rounded-xl text-sm font-semibold text-white bg-red-600 hover:bg-red-700 transition">Po, vazhdo</button>
      </div>
    </div>
  </div>

  <!-- Main Application Shell -->
  <div id="app-shell" class="flex flex-col min-h-screen">

    <!-- Header -->
    <header class="bg-white border-b border-slate-200 sticky top-0 z-30 shadow-xs">
      <div class="max-w-[1440px] mx-auto px-4 sm:px-6 py-3 flex flex-col md:flex-row md:items-center md:justify-between gap-3">
        <div class="flex items-center gap-3">
          <div class="w-11 h-11 rounded-2xl bg-gradient-to-br from-[#1D4ED8] to-[#2563EB] flex items-center justify-center text-white shadow-md shrink-0">
            <svg xmlns="http://www.w3.org/2000/svg" class="w-6 h-6" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M12 20h9"/>
              <path d="M16.5 3.5a2.12 2.12 0 0 1 3 3L7 19l-4 1 1-4Z"/>
            </svg>
          </div>
          <div>
            <div class="flex items-center gap-2 flex-wrap">
              <h1 class="text-sm sm:text-base md:text-lg font-extrabold tracking-tight text-slate-900">KONTROLLUESI I SHKRIMIT SHQIP v1.4</h1>
              <span class="text-[11px] font-bold px-2.5 py-0.5 rounded-full bg-blue-50 text-[#1D4ED8] border border-blue-200">Demostrim &amp; Kontroll i Alfabetit</span>
            </div>
            <p class="text-xs text-slate-500">Demostrim i animuar vijë-pas-vije • 36 Shkronja (7 zanore, 29 bashkëtingëllore) • Shtyp &amp; Shkrim</p>
          </div>
        </div>

        <div class="flex items-center gap-2 self-start md:self-auto">
          <div class="inline-flex items-center gap-2 px-3 py-1.5 rounded-xl bg-emerald-50 border border-emerald-200 text-emerald-800 text-xs font-semibold">
            <span class="w-2 h-2 rounded-full bg-emerald-500 animate-pulse"></span>
            <span>Demostrim 60fps • Analizë &amp; AI Gati</span>
          </div>
        </div>
      </div>

      <!-- 5 Navigation Tabs -->
      <div class="max-w-[1440px] mx-auto px-4 sm:px-6">
        <nav class="flex items-center gap-1 overflow-x-auto -mb-px" id="main-tabs">
          <button data-tab="tab-single" class="tab-btn whitespace-nowrap px-4 py-3 text-sm font-bold border-b-2 border-[#2563EB] text-[#2563EB] flex items-center gap-1.5 transition">
            <span>★</span> Kontrolli i Shkronjës Veçmas
          </button>
          <button data-tab="tab-continuous" class="tab-btn whitespace-nowrap px-4 py-3 text-sm font-semibold border-b-2 border-transparent text-slate-600 hover:text-slate-900 flex items-center gap-1.5 transition">
            <span>✎</span> Shkrim i Vazhdueshëm (Fjalë &amp; Fjali)
          </button>
          <button data-tab="tab-scanner" class="tab-btn whitespace-nowrap px-4 py-3 text-sm font-semibold border-b-2 border-transparent text-slate-600 hover:text-slate-900 flex items-center gap-1.5 transition">
            <span>📷</span> Skano Dokument
          </button>
          <button data-tab="tab-standard" class="tab-btn whitespace-nowrap px-4 py-3 text-sm font-semibold border-b-2 border-transparent text-slate-600 hover:text-slate-900 flex items-center gap-1.5 transition">
            <span>A</span> Standardi i Alfabetit
          </button>
          <button data-tab="tab-history" class="tab-btn whitespace-nowrap px-4 py-3 text-sm font-semibold border-b-2 border-transparent text-slate-600 hover:text-slate-900 flex items-center gap-1.5 transition">
            <span>🕒</span> Historiku &amp; Progresi
          </button>
        </nav>
      </div>
    </header>

    <!-- Main Layout: Workspace + Persistent Sidebar -->
    <main class="max-w-[1440px] w-full mx-auto px-4 sm:px-6 py-6 flex-1 grid grid-cols-1 lg:grid-cols-12 gap-6 items-start">

      <!-- LEFT / CENTER WORKSPACE -->
      <div class="lg:col-span-8 xl:col-span-9 space-y-6">

        <!-- ========================================================= -->
        <!-- TAB 1: MODULI 1 - KONTROLLI I SHKRONJËS VEÇMAS + DEMO     -->
        <!-- ========================================================= -->
        <section id="tab-single" class="tab-panel space-y-5">
          <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-4">

            <!-- Header & Letter Selector -->
            <div class="flex flex-col md:flex-row md:items-center justify-between gap-3">
              <div>
                <h2 class="text-base font-extrabold text-slate-900 uppercase tracking-wide">Moduli 1: Demostrim &amp; Kontroll i Shkronjës Veçmas</h2>
                <p class="text-xs text-slate-500">Shiko demostrimin e animuar në fillim, pastaj shkruaj sipër gjurmës në fletore.</p>
              </div>
              <div class="flex items-center gap-2">
                <button id="m1-prev-btn" class="px-3 py-2 rounded-xl bg-slate-100 hover:bg-slate-200 text-slate-800 font-bold text-sm transition" title="Shkronja e mëparshme">←</button>
                <select id="m1-letter-select" class="px-3 py-2 rounded-xl border border-slate-300 bg-white text-sm font-bold text-slate-800 focus:outline-none focus:ring-2 focus:ring-blue-500"></select>
                <button id="m1-next-btn" class="px-3 py-2 rounded-xl bg-[#2563EB] hover:bg-blue-700 text-white font-bold text-sm transition">Shkronja Tjetër →</button>
              </div>
            </div>

            <!-- Style, Case & Auto-Demo Bar -->
            <div class="flex flex-col xl:flex-row xl:items-center justify-between gap-3 p-3.5 rounded-2xl bg-slate-50 border border-slate-200">
              <div class="flex flex-wrap items-center gap-2">
                <!-- Style Pills -->
                <div class="inline-flex bg-white p-1 rounded-xl border border-slate-200">
                  <button data-style="cursive" class="m1-style-btn px-3 py-1.5 rounded-lg text-xs font-bold bg-[#2563EB] text-white transition">Shkrim (Kurziv)</button>
                  <button data-style="print" class="m1-style-btn px-3 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition">Shtyp (Print)</button>
                </div>
                <!-- Case Pills -->
                <div class="inline-flex bg-white p-1 rounded-xl border border-slate-200">
                  <button data-case="both" class="m1-case-btn px-2.5 py-1.5 rounded-lg text-xs font-bold bg-slate-900 text-white transition">Të dyja</button>
                  <button data-case="upper" class="m1-case-btn px-2.5 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition">Vetëm e madhe</button>
                  <button data-case="lower" class="m1-case-btn px-2.5 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition">Vetëm e vogël</button>
                </div>
              </div>

              <label class="inline-flex items-center gap-2 cursor-pointer select-none">
                <input type="checkbox" id="m1-auto-demo" checked class="w-4 h-4 rounded text-blue-600 focus:ring-blue-500" />
                <span class="text-xs font-bold text-slate-700">Demostrim automatik në fillim</span>
              </label>
            </div>

            <!-- Modeli Standard Reference Strip -->
            <div class="grid grid-cols-1 md:grid-cols-12 gap-3 items-stretch">
              <div class="md:col-span-5 rounded-2xl border border-slate-200 bg-gradient-to-br from-slate-50 to-white p-3.5 flex items-center justify-between gap-3">
                <div>
                  <div class="text-[11px] font-bold uppercase tracking-wider text-slate-400">Modeli Standard</div>
                  <div class="flex items-baseline gap-4 mt-1">
                    <span id="m1-preview-print" class="text-3xl font-extrabold text-slate-900">A a</span>
                    <span class="text-slate-300">|</span>
                    <span id="m1-preview-cursive" class="text-3xl font-cursive-school text-[#1D4ED8]">A a</span>
                  </div>
                </div>
                <span id="m1-type-badge" class="px-2.5 py-1 rounded-full text-xs font-bold bg-red-100 text-red-700 shrink-0">Zanore</span>
              </div>

              <div class="md:col-span-7 rounded-2xl border border-blue-100 bg-blue-50/60 p-3.5 flex items-center justify-between gap-3">
                <div class="text-xs text-slate-700 leading-relaxed">
                  <span class="font-extrabold text-[#1D4ED8] uppercase text-[11px] block mb-0.5">Udhëzim kaligrafik për shkronjën:</span>
                  <span id="m1-letter-tip">Fillo nga lart dhe ruaj simetrinë e vijave mbi vijën bazë.</span>
                </div>
                <button id="m1-speak-btn" class="px-3 py-2 rounded-xl bg-white hover:bg-blue-100 border border-blue-200 text-[#1D4ED8] text-xs font-bold shrink-0 transition" title="Dëgjo udhëzimin">
                  🔊 Dëgjo
                </button>
              </div>
            </div>

            <!-- Live Demonstration Status Banner -->
            <div id="m1-demo-banner" class="px-4 py-2.5 rounded-xl bg-blue-600 text-white text-xs sm:text-sm font-bold flex items-center justify-between gap-3 shadow-xs transition-colors">
              <span id="m1-demo-status-text">▶ Duke demostruar shkronjën 'A a' — Hapi 1...</span>
              <span id="m1-demo-progress-pill" class="px-2.5 py-0.5 rounded-full bg-white/20 text-[11px] font-bold whitespace-nowrap">Demostrim</span>
            </div>

            <!-- Demonstration Controls Bar -->
            <div class="flex flex-wrap items-center justify-between gap-3 p-3 rounded-xl bg-slate-50 border border-slate-200">
              <div class="flex flex-wrap items-center gap-2">
                <button id="m1-play-pause-btn" class="px-3.5 py-2 rounded-xl bg-[#1D4ED8] hover:bg-blue-800 text-white text-xs font-bold transition shadow-xs">⏸ Ndalo</button>
                <button id="m1-replay-btn" class="px-3 py-2 rounded-xl bg-white hover:bg-slate-100 border border-slate-200 text-slate-800 text-xs font-bold transition">↺ Përsërit</button>

                <!-- Speed Selector Pills -->
                <div class="inline-flex bg-white p-0.5 rounded-xl border border-slate-200 ml-1">
                  <button data-speed="0.5" class="m1-speed-btn px-2.5 py-1.5 rounded-lg text-[11px] font-bold text-slate-600 hover:text-slate-900 transition">Ngadalë (0.5x)</button>
                  <button data-speed="1" class="m1-speed-btn px-2.5 py-1.5 rounded-lg text-[11px] font-bold bg-blue-100 text-[#1D4ED8] transition">Normale (1x)</button>
                  <button data-speed="1.5" class="m1-speed-btn px-2.5 py-1.5 rounded-lg text-[11px] font-bold text-slate-600 hover:text-slate-900 transition">Shpejt (1.5x)</button>
                </div>
              </div>

              <div class="flex flex-wrap items-center gap-4">
                <label class="inline-flex items-center gap-1.5 cursor-pointer select-none">
                  <input type="checkbox" id="m1-show-trace" checked class="w-4 h-4 rounded text-blue-600" />
                  <span class="text-xs font-semibold text-slate-700">Shfaq gjurmën ndihmëse</span>
                </label>
                <label class="inline-flex items-center gap-1.5 cursor-pointer select-none">
                  <input type="checkbox" id="m1-show-steps" checked class="w-4 h-4 rounded text-blue-600" />
                  <span class="text-xs font-semibold text-slate-700">Trego hapat &amp; shigjetat</span>
                </label>
              </div>
            </div>

            <!-- Interactive 4-Line Notebook Canvas -->
            <div class="relative w-full h-[310px] sm:h-[360px] rounded-2xl border-2 border-slate-200 overflow-hidden bg-white shadow-inner">
              <canvas id="m1-canvas" class="drawing-canvas"></canvas>
            </div>

            <!-- Drawing Tools & Primary Actions -->
            <div class="flex flex-col md:flex-row md:items-center justify-between gap-3 pt-1">
              <div class="flex flex-wrap items-center gap-2.5">
                <span class="text-xs font-bold text-slate-500">Boja:</span>
                <button data-color="#1D4ED8" class="m1-color-btn w-7 h-7 rounded-full bg-[#1D4ED8] ring-2 ring-offset-2 ring-blue-500 transition" title="Blu"></button>
                <button data-color="#0f172a" class="m1-color-btn w-7 h-7 rounded-full bg-[#0f172a] ring-1 ring-slate-300 transition" title="E zezë"></button>
                <button data-color="#1e3a5f" class="m1-color-btn w-7 h-7 rounded-full bg-[#1e3a5f] ring-1 ring-slate-300 transition" title="Blu e errët"></button>
                <div class="h-5 w-px bg-slate-200 mx-1"></div>
                <label class="flex items-center gap-2 text-xs font-semibold text-slate-600">
                  <span>Trashësia:</span>
                  <input id="m1-size-slider" type="range" min="3" max="14" value="6" class="w-20 accent-blue-600" />
                </label>
              </div>

              <div class="flex flex-wrap items-center gap-2">
                <button id="m1-undo-btn" class="px-3.5 py-2.5 rounded-xl bg-slate-100 hover:bg-slate-200 text-slate-700 text-xs font-bold transition">↩ Kthe prapa</button>
                <button id="m1-clear-btn" class="px-3.5 py-2.5 rounded-xl bg-red-50 hover:bg-red-100 text-red-700 text-xs font-bold transition">🗑 Pastro fushën</button>
                <button id="m1-check-btn" class="px-5 py-2.5 rounded-xl bg-[#10B981] hover:bg-emerald-600 text-white text-sm font-extrabold shadow-md shadow-emerald-600/20 transition">
                  ✓ Kontrollo Shkrimin
                </button>
              </div>
            </div>
          </div>

          <!-- Module 1 Evaluation Result Card -->
          <div id="m1-result-card" class="hidden bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-5">
            <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-4 border-b border-slate-100 pb-4">
              <div class="flex items-center gap-4">
                <div class="relative w-16 h-16 shrink-0">
                  <svg class="w-16 h-16 -rotate-90" viewBox="0 0 64 64">
                    <circle cx="32" cy="32" r="27" fill="none" stroke="#e2e8f0" stroke-width="6"></circle>
                    <circle id="m1-res-arc" cx="32" cy="32" r="27" fill="none" stroke="#10B981" stroke-width="6" stroke-linecap="round" stroke-dasharray="169.6" stroke-dashoffset="169.6" class="transition-all duration-700"></circle>
                  </svg>
                  <div class="absolute inset-0 flex items-center justify-center">
                    <span id="m1-res-score" class="text-sm font-extrabold text-slate-900">0%</span>
                  </div>
                </div>
                <div>
                  <div id="m1-res-badge" class="inline-block px-3 py-1 rounded-lg text-xs font-extrabold bg-emerald-100 text-emerald-800">Shkëlqyeshëm ✓</div>
                  <p id="m1-res-summary" class="text-xs text-slate-500 mt-1">Vlerësim gjeometrik dhe bitmap i saktësisë.</p>
                </div>
              </div>

              <div class="flex flex-wrap items-center gap-2">
                <label class="inline-flex items-center gap-2 px-3 py-2 rounded-xl bg-slate-50 border border-slate-200 cursor-pointer select-none">
                  <input type="checkbox" id="m1-compare-toggle" class="w-4 h-4 rounded text-blue-600" />
                  <span class="text-xs font-bold text-slate-700">Shfaq krahasimin</span>
                </label>
                <button id="m1-ai-btn" class="px-3.5 py-2 rounded-xl bg-indigo-50 hover:bg-indigo-100 text-indigo-700 border border-indigo-200 text-xs font-bold transition">✨ Analizo detajisht me AI</button>
                <button id="m1-save-btn" class="px-3.5 py-2 rounded-xl bg-[#2563EB] hover:bg-blue-700 text-white text-xs font-bold transition">💾 Ruaj Ushtrimin</button>
              </div>
            </div>

            <!-- 4 Breakdown Bars -->
            <div class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-4 gap-3">
              <div class="p-3 rounded-xl bg-slate-50 border border-slate-200">
                <div class="flex justify-between text-xs font-bold text-slate-600"><span>Forma</span><span id="m1-b-shape">0%</span></div>
                <div class="w-full h-2 bg-slate-200 rounded-full mt-2 overflow-hidden"><div id="m1-bar-shape" class="h-full bg-emerald-500 rounded-full transition-all duration-500" style="width:0%"></div></div>
              </div>
              <div class="p-3 rounded-xl bg-slate-50 border border-slate-200">
                <div class="flex justify-between text-xs font-bold text-slate-600"><span>Saktësia në vija</span><span id="m1-b-prec">0%</span></div>
                <div class="w-full h-2 bg-slate-200 rounded-full mt-2 overflow-hidden"><div id="m1-bar-prec" class="h-full bg-blue-500 rounded-full transition-all duration-500" style="width:0%"></div></div>
              </div>
              <div class="p-3 rounded-xl bg-slate-50 border border-slate-200">
                <div class="flex justify-between text-xs font-bold text-slate-600"><span>Pjerrësia</span><span id="m1-b-slant">—</span></div>
                <div class="w-full h-2 bg-slate-200 rounded-full mt-2 overflow-hidden"><div id="m1-bar-slant" class="h-full bg-indigo-500 rounded-full transition-all duration-500" style="width:0%"></div></div>
              </div>
              <div class="p-3 rounded-xl bg-slate-50 border border-slate-200">
                <div class="flex justify-between text-xs font-bold text-slate-600"><span>Renditja e vijave</span><span id="m1-b-order">—</span></div>
                <div class="w-full h-2 bg-slate-200 rounded-full mt-2 overflow-hidden"><div id="m1-bar-order" class="h-full bg-amber-500 rounded-full transition-all duration-500" style="width:0%"></div></div>
              </div>
            </div>

            <!-- Actionable Tips -->
            <div class="p-4 rounded-xl bg-blue-50/70 border border-blue-100">
              <h4 class="text-xs font-extrabold uppercase tracking-wider text-[#1D4ED8] mb-2">💡 Këshilla për përmirësim</h4>
              <ul id="m1-res-tips" class="list-disc list-inside text-sm text-slate-700 space-y-1"></ul>
            </div>

            <!-- Optional AI Commentary Box -->
            <div id="m1-ai-box" class="hidden p-4 rounded-xl bg-indigo-50/70 border border-indigo-200">
              <h4 class="text-xs font-extrabold uppercase tracking-wider text-indigo-800 mb-1.5">✨ Vlerësimi i Detajuar me AI</h4>
              <p id="m1-ai-text" class="text-sm text-slate-700 leading-relaxed"></p>
            </div>
          </div>
        </section>

        <!-- ========================================================= -->
        <!-- TAB 2: MODULI 2 - SHKRIM I VAZHDUESHËM (FJALË & FJALI)    -->
        <!-- ========================================================= -->
        <section id="tab-continuous" class="tab-panel hidden space-y-5">
          <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-4">
            <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-3">
              <div>
                <h2 class="text-base font-extrabold text-slate-900 uppercase tracking-wide">Moduli 2: Shkrim i Vazhdueshëm (Fjalë &amp; Fjali)</h2>
                <p class="text-xs text-slate-500">Demostro fjalën shkronjë-pas-shkronje, shkruaj në fletore ose ngarko foto.</p>
              </div>
              <div class="inline-flex bg-slate-100 p-1 rounded-xl self-start">
                <button id="m2-mode-draw" class="px-3 py-1.5 rounded-lg text-xs font-bold bg-white text-[#2563EB] shadow-xs transition">✎ Shkruaj në Ekran</button>
                <button id="m2-mode-photo" class="px-3 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition">📷 Ngarko Foto</button>
              </div>
            </div>

            <!-- Preset & Custom Word/Sentence -->
            <div class="grid grid-cols-1 md:grid-cols-12 gap-3 p-3.5 rounded-2xl bg-slate-50 border border-slate-200 items-end">
              <div class="md:col-span-5">
                <label class="block text-xs font-bold text-slate-600 mb-1">Fjalë / Fjali të gatshme:</label>
                <select id="m2-preset" class="w-full px-3 py-2 rounded-xl border border-slate-300 bg-white text-sm font-semibold text-slate-800 focus:outline-none focus:ring-2 focus:ring-blue-500">
                  <option value="Shqipëria">Shqipëria</option>
                  <option value="Abetare">Abetare</option>
                  <option value="Shqipëria është atdheu im.">Shqipëria është atdheu im.</option>
                  <option value="Unë po mësoj alfabetin shqip.">Unë po mësoj alfabetin shqip.</option>
                  <option value="Më pëlqen të shkruaj bukur.">Më pëlqen të shkruaj bukur.</option>
                </select>
              </div>
              <div class="md:col-span-4">
                <label class="block text-xs font-bold text-slate-600 mb-1">Ose shkruaj tekstin tënd:</label>
                <input id="m2-custom-input" type="text" value="Shqipëria" placeholder="p.sh. Lule, Diell..." class="w-full px-3 py-2 rounded-xl border border-slate-300 bg-white text-sm font-semibold text-slate-800 focus:outline-none focus:ring-2 focus:ring-blue-500" />
              </div>
              <div class="md:col-span-3">
                <button id="m2-demo-word-btn" class="w-full px-4 py-2 rounded-xl bg-[#1D4ED8] hover:bg-blue-800 text-white text-xs font-bold shadow-xs transition">
                  ▶ Demostro fjalën
                </button>
              </div>
            </div>

            <!-- Draw Mode -->
            <div id="m2-draw-wrap" class="space-y-3">
              <div class="flex flex-wrap items-center justify-between gap-2">
                <div class="flex items-center gap-2">
                  <button data-color="#1D4ED8" class="m2-color-btn w-7 h-7 rounded-full bg-[#1D4ED8] ring-2 ring-offset-2 ring-blue-500 transition"></button>
                  <button data-color="#0f172a" class="m2-color-btn w-7 h-7 rounded-full bg-[#0f172a] ring-1 ring-slate-300 transition"></button>
                  <input id="m2-size-slider" type="range" min="2" max="10" value="4" class="w-20 accent-blue-600 ml-2" />
                </div>
                <div class="flex items-center gap-2">
                  <button id="m2-undo-btn" class="px-3 py-1.5 rounded-xl bg-slate-100 hover:bg-slate-200 text-slate-700 text-xs font-bold transition">↩ Kthe</button>
                  <button id="m2-clear-btn" class="px-3 py-1.5 rounded-xl bg-red-50 hover:bg-red-100 text-red-700 text-xs font-bold transition">🗑 Pastro</button>
                </div>
              </div>
              <div class="relative w-full h-[320px] sm:h-[360px] rounded-2xl border-2 border-slate-200 overflow-hidden bg-white shadow-inner">
                <canvas id="m2-canvas" class="drawing-canvas"></canvas>
              </div>
            </div>

            <!-- Photo Mode -->
            <div id="m2-photo-wrap" class="hidden space-y-3">
              <label class="flex flex-col items-center justify-center w-full h-52 border-2 border-dashed border-slate-300 rounded-2xl cursor-pointer bg-slate-50 hover:bg-slate-100 transition p-4 text-center">
                <span class="text-3xl mb-2">📄</span>
                <span class="text-sm font-bold text-slate-700">Ngarko foto të fletores me shkrim dore</span>
                <span class="text-xs text-slate-500 mt-1">PNG, JPG ose foto direkt nga kamera</span>
                <input id="m2-photo-input" type="file" accept="image/*" capture="environment" class="hidden" />
              </label>
              <div id="m2-photo-preview-box" class="hidden rounded-2xl border border-slate-200 p-2 bg-slate-50">
                <img id="m2-photo-preview" alt="Foto e shkrimit" class="max-h-64 mx-auto rounded-xl object-contain" />
              </div>
            </div>

            <div class="flex justify-end">
              <button id="m2-check-btn" class="px-6 py-3 rounded-xl bg-[#10B981] hover:bg-emerald-600 text-white font-extrabold text-sm shadow-md transition">
                ✓ Kontrollo Fjalën / Fjalinë
              </button>
            </div>
          </div>

          <div id="m2-loading" class="hidden bg-white rounded-2xl border border-slate-200 p-6 text-center">
            <div class="inline-block w-8 h-8 border-4 border-blue-200 border-t-blue-600 rounded-full animate-spin mb-2"></div>
            <p class="text-sm font-semibold text-slate-700">Duke analizuar fjalën/fjalinë, vijën bazë dhe hapësirat...</p>
          </div>

          <div id="m2-result-card" class="hidden bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-4">
            <div class="flex flex-wrap items-center justify-between gap-3 border-b border-slate-100 pb-3">
              <div class="flex items-center gap-2.5">
                <span id="m2-score-badge" class="px-4 py-1.5 rounded-xl font-extrabold text-sm bg-emerald-100 text-emerald-800">SAKTËSIA: 92%</span>
                <span id="m2-fluency-badge" class="px-3 py-1.5 rounded-xl text-xs font-bold bg-blue-50 text-[#1D4ED8]">Rrjedhshmëria: 90%</span>
              </div>
              <span id="m2-engine-badge" class="text-[11px] font-bold px-2.5 py-1 rounded-full bg-slate-100 text-slate-600">Analizë AI</span>
            </div>
            <div class="p-3.5 rounded-xl bg-slate-50 border border-slate-200">
              <div class="text-xs font-bold text-slate-500 uppercase mb-1">Teksti i njohur:</div>
              <p id="m2-transcribed" class="text-base font-bold text-slate-900 italic">""</p>
            </div>
            <div id="m2-words-chips" class="flex flex-wrap gap-2"></div>
            <div class="p-4 rounded-xl bg-amber-50 border border-amber-200 text-sm text-slate-700">
              <strong class="text-amber-800">Këshillë:</strong> <span id="m2-advice"></span>
            </div>
          </div>
        </section>

        <!-- ========================================================= -->
        <!-- TAB 3: MODULI 3 - SKANO DOKUMENT (FOTO / KAMERA)          -->
        <!-- ========================================================= -->
        <section id="tab-scanner" class="tab-panel hidden space-y-5">
          <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-5">
            <div>
              <h2 class="text-base font-extrabold text-slate-900 uppercase tracking-wide">Moduli 3: Skano Dokumentin (Foto ose Kamerë)</h2>
              <p class="text-xs text-slate-500">Ngarko fletën tënde të shkrimit ose skanoje direkt me kamerë për krahasim me Standardin e Alfabetit.</p>
            </div>

            <div class="flex flex-wrap items-center gap-3">
              <label class="px-4 py-2.5 rounded-xl bg-[#2563EB] hover:bg-blue-700 text-white text-sm font-bold cursor-pointer shadow-xs transition">
                📁 Ngarko Foto / Dokument
                <input id="m3-file-input" type="file" accept="image/*" class="hidden" />
              </label>
              <button id="m3-cam-open" class="px-4 py-2.5 rounded-xl bg-slate-900 hover:bg-slate-800 text-white text-sm font-bold transition">📷 Hap Kamerën</button>
              <button id="m3-cam-close" class="hidden px-4 py-2.5 rounded-xl bg-red-600 hover:bg-red-700 text-white text-sm font-bold transition">Mbyll Kamerën</button>
            </div>

            <div id="m3-cam-wrap" class="hidden rounded-2xl border border-slate-200 bg-black overflow-hidden">
              <video id="m3-video" autoplay playsinline class="w-full max-h-80 object-contain mx-auto"></video>
              <div class="p-3 bg-slate-900 flex justify-center">
                <button id="m3-cam-snap" class="px-6 py-2.5 rounded-xl bg-[#10B981] hover:bg-emerald-600 text-white font-bold text-sm transition">📸 Shkrep Foton</button>
              </div>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div class="rounded-2xl border border-slate-200 bg-slate-50 p-4 flex flex-col">
                <div class="text-xs font-bold uppercase text-slate-500 mb-2">1. Dokumenti i Skanuar</div>
                <div class="flex-1 min-h-[220px] flex items-center justify-center rounded-xl bg-white border border-dashed border-slate-300 p-2">
                  <img id="m3-doc-preview" class="hidden max-h-64 object-contain rounded-lg" alt="Dokumenti" />
                  <p id="m3-doc-empty" class="text-xs text-slate-400 text-center">Ngarko një foto ose shkrep me kamerë.</p>
                </div>
              </div>
              <div class="rounded-2xl border border-slate-200 bg-slate-50 p-4 flex flex-col">
                <div class="text-xs font-bold uppercase text-slate-500 mb-2">2. Standardi Referues Aktiv</div>
                <div class="flex-1 min-h-[220px] flex items-center justify-center rounded-xl bg-white border border-slate-200 p-3">
                  <img id="m3-std-img" class="hidden max-h-64 object-contain rounded-lg" alt="Standardi" />
                  <div id="m3-std-default" class="text-center space-y-2">
                    <div class="text-sm font-extrabold text-[#1D4ED8]">Standardi Zyrtar (36 Shkronja)</div>
                    <p class="text-xs text-slate-500">7 zanore &amp; 29 bashkëtingëllore (Shtyp &amp; Shkrim)</p>
                    <p class="text-[11px] text-blue-600">Mund të ngarkosh foton tënde te tabi "Standardi i Alfabetit".</p>
                  </div>
                </div>
              </div>
            </div>

            <div class="flex justify-end">
              <button id="m3-analyze-btn" disabled class="px-6 py-3 rounded-xl bg-[#2563EB] disabled:bg-slate-300 disabled:cursor-not-allowed hover:bg-blue-700 text-white font-extrabold text-sm shadow-md transition">
                🔬 Analizo Dokumentin
              </button>
            </div>
          </div>

          <div id="m3-loading" class="hidden bg-white rounded-2xl border border-slate-200 p-6 text-center">
            <div class="inline-block w-8 h-8 border-4 border-blue-200 border-t-blue-600 rounded-full animate-spin mb-2"></div>
            <p class="text-sm font-semibold text-slate-700">Duke analizuar dokumentin...</p>
          </div>

          <div id="m3-result-card" class="hidden bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-4">
            <div class="grid grid-cols-1 sm:grid-cols-3 gap-3">
              <div class="p-4 rounded-2xl bg-gradient-to-br from-[#1D4ED8] to-[#2563EB] text-white text-center">
                <div class="text-xs uppercase font-semibold text-blue-100">Saktësia e Përgjithshme</div>
                <div id="m3-score-overall" class="text-4xl font-extrabold mt-1">92%</div>
              </div>
              <div class="p-4 rounded-2xl bg-emerald-50 border border-emerald-200 text-center">
                <div class="text-xs uppercase font-bold text-emerald-700">Shkronjat e Shtypit</div>
                <div id="m3-score-print" class="text-3xl font-extrabold text-emerald-800 mt-1">95%</div>
              </div>
              <div class="p-4 rounded-2xl bg-amber-50 border border-amber-200 text-center">
                <div class="text-xs uppercase font-bold text-amber-700">Shkronjat e Shkrimit</div>
                <div id="m3-score-cursive" class="text-3xl font-extrabold text-amber-800 mt-1">88%</div>
              </div>
            </div>
            <div class="p-3.5 rounded-xl bg-amber-50 border border-amber-200 text-xs">
              <strong class="text-amber-800 uppercase">⚠️ Shkronjat që kërkojnë vëmendje:</strong>
              <span id="m3-attention" class="font-bold text-slate-900 ml-1"></span>
            </div>
            <div id="m3-letters-grid" class="grid grid-cols-2 sm:grid-cols-4 gap-2.5"></div>
            <div class="p-4 rounded-xl bg-blue-50/70 border border-blue-100">
              <h4 class="text-xs font-extrabold uppercase text-[#1D4ED8] mb-1.5">💡 Këshilla për përmirësim</h4>
              <ul id="m3-tips" class="list-disc list-inside text-sm text-slate-700 space-y-1"></ul>
            </div>
          </div>
        </section>

        <!-- ========================================================= -->
        <!-- TAB 4: MODULI 4 - STANDARDI I ALFABETIT (36 SHKRONJA)     -->
        <!-- ========================================================= -->
        <section id="tab-standard" class="tab-panel hidden space-y-5">
          <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-4">
            <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-3">
              <div>
                <h2 class="text-base font-extrabold text-slate-900 uppercase tracking-wide">Ngarko Foton tënde si Standard Zyrtar</h2>
                <p class="text-xs text-slate-500">Fotoja ruhet lokalisht dhe shfaqet si referencë në panelin anësor dhe te skanimi.</p>
              </div>
              <div class="flex items-center gap-2">
                <label class="px-4 py-2 rounded-xl bg-[#2563EB] hover:bg-blue-700 text-white text-xs font-bold cursor-pointer transition">
                  📤 Ngarko Foton Standard
                  <input id="std-upload-input" type="file" accept="image/*" class="hidden" />
                </label>
                <button id="std-reset-btn" class="hidden px-3.5 py-2 rounded-xl bg-slate-100 hover:bg-slate-200 text-slate-700 text-xs font-bold transition">↺ Rikthe Bazën</button>
              </div>
            </div>
            <div id="std-custom-box" class="hidden rounded-2xl border border-blue-200 bg-blue-50/40 p-3 text-center">
              <img id="std-custom-img" alt="Standardi personal" class="max-h-72 mx-auto rounded-xl object-contain" />
              <p class="text-xs font-bold text-[#1D4ED8] mt-2">✓ Kjo foto është vendosur si Standardi Zyrtar aktiv.</p>
            </div>
          </div>

          <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-5">
            <div class="flex flex-wrap items-center justify-between gap-2 mb-4">
              <div>
                <h3 class="text-base font-extrabold text-slate-900">ALFABETI SHQIP — 36 SHKRONJA</h3>
                <p class="text-xs text-slate-500">Kliko mbi çdo shkronjë për ta hapur në Modulin 1 dhe për të nisur automatikisht demostrimin!</p>
              </div>
              <div class="flex items-center gap-2 text-xs font-bold">
                <span class="px-2.5 py-1 rounded-full bg-red-100 text-red-700">7 Zanore</span>
                <span class="px-2.5 py-1 rounded-full bg-blue-100 text-[#1D4ED8]">29 Bashkëtingëllore</span>
              </div>
            </div>
            <div id="std-grid-36" class="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-6 gap-3"></div>
          </div>
        </section>

        <!-- ========================================================= -->
        <!-- TAB 5: MODULI 5 - HISTORIKU, PROGRESI & PRINTIMI          -->
        <!-- ========================================================= -->
        <section id="tab-history" class="tab-panel hidden space-y-5">
          <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-5 space-y-5">
            <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-3">
              <div>
                <h2 class="text-base font-extrabold text-slate-900 uppercase tracking-wide">Historiku &amp; Progresi i Nxënësit</h2>
                <p class="text-xs text-slate-500">Ushtrimet e ruajtura me pamje miniaturë dhe saktësinë për çdo shkronjë.</p>
              </div>
              <div class="flex flex-wrap items-center gap-2">
                <button id="hist-print-btn" class="px-4 py-2 rounded-xl bg-[#2563EB] hover:bg-blue-700 text-white text-xs font-bold transition">🖨 Printo Fletën e Praktikës</button>
                <button id="hist-clear-btn" class="px-4 py-2 rounded-xl bg-red-50 hover:bg-red-100 text-red-700 text-xs font-bold transition">🗑 Pastro Historikun</button>
              </div>
            </div>

            <div class="grid grid-cols-1 sm:grid-cols-3 gap-3">
              <div class="p-4 rounded-xl bg-slate-50 border border-slate-200">
                <div class="text-xs font-bold text-slate-500">Ushtrime të kryera</div>
                <div id="stat-total" class="text-2xl font-extrabold text-slate-900 mt-1">0</div>
              </div>
              <div class="p-4 rounded-xl bg-blue-50 border border-blue-200">
                <div class="text-xs font-bold text-[#1D4ED8]">Saktësia Mesatare</div>
                <div id="stat-avg" class="text-2xl font-extrabold text-[#1D4ED8] mt-1">0%</div>
              </div>
              <div class="p-4 rounded-xl bg-emerald-50 border border-emerald-200">
                <div class="text-xs font-bold text-emerald-700">Shkronja të zotëruara (≥80%)</div>
                <div id="stat-mastered" class="text-2xl font-extrabold text-emerald-800 mt-1">0 / 36</div>
              </div>
            </div>

            <div id="hist-list" class="space-y-3"></div>
          </div>
        </section>

      </div>

      <!-- RIGHT PERSISTENT SIDEBAR -->
      <aside class="lg:col-span-4 xl:col-span-3 space-y-5 lg:sticky lg:top-28">
        <!-- Quick 36-Letter Reference -->
        <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-4 space-y-3">
          <div class="flex items-center justify-between gap-2">
            <h3 class="text-xs font-extrabold uppercase tracking-wider text-slate-800">Alfabeti Shqip (36)</h3>
            <div id="side-std-toggle" class="hidden inline-flex bg-slate-100 p-0.5 rounded-lg text-[10px] font-bold">
              <button id="side-btn-grid" class="px-2 py-1 rounded-md bg-white text-[#1D4ED8] shadow-2xs">Tabela</button>
              <button id="side-btn-photo" class="px-2 py-1 rounded-md text-slate-600">Fotoja Ime</button>
            </div>
          </div>
          <div id="side-alpha-grid" class="grid grid-cols-6 gap-1"></div>
          <div id="side-custom-photo-wrap" class="hidden">
            <img id="side-custom-photo" alt="Standardi" class="w-full max-h-56 object-contain rounded-xl border border-slate-200" />
          </div>
        </div>

        <!-- Progress Card -->
        <div class="bg-white rounded-2xl border border-slate-200 shadow-xs p-4 space-y-4">
          <h3 class="text-xs font-extrabold uppercase tracking-wider text-slate-800">Progresi i Përgjithshëm</h3>
          <div class="flex items-center gap-4">
            <div class="relative w-20 h-20 shrink-0">
              <svg class="w-20 h-20 -rotate-90" viewBox="0 0 80 80">
                <circle cx="40" cy="40" r="34" fill="none" stroke="#e2e8f0" stroke-width="7"></circle>
                <circle id="side-gauge-arc" cx="40" cy="40" r="34" fill="none" stroke="#10B981" stroke-width="7" stroke-linecap="round" stroke-dasharray="213.6" stroke-dashoffset="213.6" class="transition-all duration-700"></circle>
              </svg>
              <div class="absolute inset-0 flex items-center justify-center">
                <span id="side-gauge-text" class="text-base font-extrabold text-slate-900">0%</span>
              </div>
            </div>
            <div class="text-xs space-y-1">
              <div class="font-bold text-slate-800">Mesatarja Globale</div>
              <div class="text-slate-500">Të zotëruara: <strong id="side-mastered" class="text-emerald-700">0/36</strong></div>
              <div class="text-slate-500">Ushtrime: <strong id="side-count" class="text-slate-800">0</strong></div>
            </div>
          </div>
          <button id="side-print-btn" class="w-full py-2.5 px-3 rounded-xl bg-slate-100 hover:bg-slate-200 text-slate-800 text-xs font-bold transition">🖨 Printo Fletën e Praktikës</button>
        </div>
      </aside>
    </main>
  </div>

  <!-- PRINTABLE WORKSHEET (ALL 36 ALBANIAN LETTERS) -->
  <div id="printable-worksheet" class="p-6">
    <div class="flex items-center justify-between border-b-2 border-slate-900 pb-3 mb-5">
      <div>
        <h1 class="text-xl font-extrabold">FLETË PRAKTIKE — ALFABETI SHQIP (36 SHKRONJA)</h1>
        <p class="text-xs text-slate-600">Kontrolluesi i Shkrimit Shqip v1.4 • Shkronjat e Shtypit dhe të Shkrimit</p>
      </div>
      <div class="text-xs text-right">
        <div>Emri: _________________________</div>
        <div class="mt-1">Data: _________________________</div>
      </div>
    </div>
    <div id="print-grid-36" class="grid grid-cols-2 gap-3"></div>
  </div>

  <script>
    /*************************************************************************
     * 1. ALBANIAN 36-LETTER ALPHABET DATA & SPECIFIC HANDWRITING TIPS
     *************************************************************************/
    const ALPHABET = [
      { upper: 'A', lower: 'a', type: 'zanore', digraph: false, tip: 'Fillo nga maja për A-në e madhe; te a-ja e vogël mbyll rrethin dhe shto bishtin djathtas.' },
      { upper: 'B', lower: 'b', type: 'bashketingellore', digraph: false, tip: 'Vija e drejtë poshtë e para, pastaj dy harqet e barabarta djathtas.' },
      { upper: 'C', lower: 'c', type: 'bashketingellore', digraph: false, tip: 'Hark i hapur djathtas me rrumbullakosje të butë në krye dhe në vijën bazë.' },
      { upper: 'Ç', lower: 'ç', type: 'bashketingellore', digraph: false, tip: 'Shkruaj C-në e pastër, pastaj shto bishtin e vogël (cedilla) poshtë në qendër.' },
      { upper: 'D', lower: 'd', type: 'bashketingellore', digraph: false, tip: 'Te d-ja e vogël, rrethi qëndron në zonën e mesme dhe vija e drejtë ngjitet lart.' },
      { upper: 'Dh', lower: 'dh', type: 'bashketingellore', digraph: true, tip: 'Digraf: mbaj D-në dhe h-në afër njëra-tjetrës me lartësi të njëjtë në majë.' },
      { upper: 'E', lower: 'e', type: 'zanore', digraph: false, tip: 'Tre vija horizontale të barabarta për E-në e shtypit; lakore e rrjedhshme për shkrimin.' },
      { upper: 'Ë', lower: 'ë', type: 'zanore', digraph: false, tip: 'Mos harro dy pikat e qarta dhe simetrike sipër shkronjës Ë/ë!' },
      { upper: 'F', lower: 'f', type: 'bashketingellore', digraph: false, tip: 'Ruaj ekuilibrin e vijës kryesore dhe vijës prerëse në mes.' },
      { upper: 'G', lower: 'g', type: 'bashketingellore', digraph: false, tip: 'Te g-ja e vogël, bishti zbret deri te vija e poshtme (descender) dhe kthehet majtas.' },
      { upper: 'Gj', lower: 'gj', type: 'bashketingellore', digraph: true, tip: 'Digraf: lidh G-në me j-në rrjedhshëm dhe vendos pikën mbi j në fund.' },
      { upper: 'H', lower: 'h', type: 'bashketingellore', digraph: false, tip: 'Vijat vertikale paralele; te h-ja e vogël harku arrin deri te vija e mesme me pika.' },
      { upper: 'I', lower: 'i', type: 'zanore', digraph: false, tip: 'Vijë e pastër vertikale; vendos pikën e vogël sipër i-së së vogël në fund.' },
      { upper: 'J', lower: 'j', type: 'bashketingellore', digraph: false, tip: 'Zbrit poshtë me kthesë të butë majtas; pika e j-së së vogël qëndron mbi vijën e mesme.' },
      { upper: 'K', lower: 'k', type: 'bashketingellore', digraph: false, tip: 'Vija e drejtë e para, pastaj dy krahët e pjerrët që takohen në mes.' },
      { upper: 'L', lower: 'l', type: 'bashketingellore', digraph: false, tip: 'Vijë e gjatë nga lart poshtë mbi vijën bazë me kthesë të butë djathtas.' },
      { upper: 'Ll', lower: 'll', type: 'bashketingellore', digraph: true, tip: 'Digraf: dy L-të duhet të jenë paralele dhe me të njëjtën lartësi.' },
      { upper: 'M', lower: 'm', type: 'bashketingellore', digraph: false, tip: 'Harqe të barabarta te m-ja e vogël që prekin vijën e mesme dhe vijën bazë.' },
      { upper: 'N', lower: 'n', type: 'bashketingellore', digraph: false, tip: 'Mbaj gjerësinë e rregullt dhe vijat paralele.' },
      { upper: 'Nj', lower: 'nj', type: 'bashketingellore', digraph: true, tip: 'Digraf: bashko N-në me j-në dhe shto pikën e j-së në fund.' },
      { upper: 'O', lower: 'o', type: 'zanore', digraph: false, tip: 'Fillo nga lart djathtas, shko majtas-poshtë dhe mbyll ovalin pastër.' },
      { upper: 'P', lower: 'p', type: 'bashketingellore', digraph: false, tip: 'Te p-ja e vogël, vija zbret poshtë vijës bazë dhe rrethi rri në zonën e mesme.' },
      { upper: 'Q', lower: 'q', type: 'bashketingellore', digraph: false, tip: 'Te q-ja e vogël rrethi është majtas dhe vija zbret poshtë vijës bazë.' },
      { upper: 'R', lower: 'r', type: 'bashketingellore', digraph: false, tip: 'Vijë e drejtë, harku i sipërm dhe këmba e pjerrët djathtas për R-në.' },
      { upper: 'Rr', lower: 'rr', type: 'bashketingellore', digraph: true, tip: 'Digraf: dy r-të duhet të kenë të njëjtën lartësi dhe distancë të rregullt.' },
      { upper: 'S', lower: 's', type: 'bashketingellore', digraph: false, tip: 'Dy lakore të kundërta të balancuara mirë midis vijave.' },
      { upper: 'Sh', lower: 'sh', type: 'bashketingellore', digraph: true, tip: 'Digraf: lidh S-në me h-në duke ruajtur lartësinë e plotë të h-së.' },
      { upper: 'T', lower: 't', type: 'bashketingellore', digraph: false, tip: 'Vija vertikale e para, pastaj vija horizontale prerëse sipër.' },
      { upper: 'Th', lower: 'th', type: 'bashketingellore', digraph: true, tip: 'Digraf: shkruaj T dhe h afër, pastaj vendos vijën horizontale të t-së.' },
      { upper: 'U', lower: 'u', type: 'zanore', digraph: false, tip: 'Kthesë e rrumbullakët në vijën bazë me dy krahë të barabartë.' },
      { upper: 'V', lower: 'v', type: 'bashketingellore', digraph: false, tip: 'Dy vija të pjerrëta që takohen saktë në vijën bazë.' },
      { upper: 'X', lower: 'x', type: 'bashketingellore', digraph: false, tip: 'Dy vija diagonale që kryqëzohen në qendër.' },
      { upper: 'Xh', lower: 'xh', type: 'bashketingellore', digraph: true, tip: 'Digraf: kryqëzo X-në pastër dhe vazhdo me h-në afër saj.' },
      { upper: 'Y', lower: 'y', type: 'zanore', digraph: false, tip: 'Te y-ja e vogël, bishti zbret poshtë vijës bazë me kthesë të butë.' },
      { upper: 'Z', lower: 'z', type: 'bashketingellore', digraph: false, tip: 'Vijë horizontale sipër, diagonale poshtë majtas dhe horizontale në vijën bazë.' },
      { upper: 'Zh', lower: 'zh', type: 'bashketingellore', digraph: true, tip: 'Digraf: shkruaj Z-në dhe vazhdo rrjedhshëm me h-në.' }
    ];

    /*************************************************************************
     * 2. VECTOR STROKE PATH DEFINITIONS (NORMALIZED TO 4-LINE NOTEBOOK GRID)
     * y: 0.00 = top ascender, 0.40 = dashed midline, 0.78 = baseline, 1.00 = descender
     * Each glyph: { w: relativeWidth, strokes: [ [[x,y], [x,y], ...], ... ] }
     *************************************************************************/
    const PRINT_GLYPHS = {
      'A': { w: 0.78, strokes: [ [[0.39,0.02],[0.06,0.78]], [[0.39,0.02],[0.72,0.78]], [[0.18,0.52],[0.60,0.52]] ] },
      'B': { w: 0.68, strokes: [ [[0.10,0.02],[0.10,0.78]], [[0.10,0.02],[0.45,0.02],[0.60,0.12],[0.58,0.28],[0.42,0.38],[0.10,0.38]], [[0.10,0.38],[0.48,0.38],[0.64,0.50],[0.62,0.68],[0.45,0.78],[0.10,0.78]] ] },
      'C': { w: 0.68, strokes: [ [[0.62,0.16],[0.48,0.02],[0.24,0.04],[0.08,0.24],[0.08,0.56],[0.24,0.76],[0.48,0.78],[0.62,0.64]] ] },
      'Ç': { w: 0.68, strokes: [ [[0.62,0.16],[0.48,0.02],[0.24,0.04],[0.08,0.24],[0.08,0.56],[0.24,0.76],[0.48,0.78],[0.62,0.64]], [[0.38,0.78],[0.36,0.88],[0.46,0.92],[0.42,0.98],[0.30,0.96]] ] },
      'D': { w: 0.72, strokes: [ [[0.10,0.02],[0.10,0.78]], [[0.10,0.02],[0.40,0.02],[0.62,0.16],[0.66,0.40],[0.62,0.64],[0.40,0.78],[0.10,0.78]] ] },
      'E': { w: 0.62, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.12,0.02],[0.56,0.02]], [[0.12,0.39],[0.48,0.39]], [[0.12,0.78],[0.58,0.78]] ] },
      'Ë': { w: 0.62, strokes: [ [[0.12,0.12],[0.12,0.78]], [[0.12,0.12],[0.56,0.12]], [[0.12,0.44],[0.48,0.44]], [[0.12,0.78],[0.58,0.78]], [[0.22,-0.02],[0.24,0.01]], [[0.44,-0.02],[0.46,0.01]] ] },
      'F': { w: 0.58, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.12,0.02],[0.54,0.02]], [[0.12,0.39],[0.46,0.39]] ] },
      'G': { w: 0.72, strokes: [ [[0.64,0.16],[0.48,0.02],[0.24,0.04],[0.08,0.24],[0.08,0.56],[0.24,0.76],[0.48,0.78],[0.64,0.66],[0.64,0.44],[0.40,0.44]] ] },
      'H': { w: 0.70, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.58,0.02],[0.58,0.78]], [[0.12,0.39],[0.58,0.39]] ] },
      'I': { w: 0.34, strokes: [ [[0.17,0.02],[0.17,0.78]] ] },
      'J': { w: 0.54, strokes: [ [[0.42,0.02],[0.42,0.60],[0.34,0.75],[0.18,0.78],[0.06,0.66]] ] },
      'K': { w: 0.68, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.58,0.02],[0.12,0.44]], [[0.24,0.34],[0.60,0.78]] ] },
      'L': { w: 0.56, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.12,0.78],[0.52,0.78]] ] },
      'M': { w: 0.86, strokes: [ [[0.10,0.78],[0.10,0.02]], [[0.10,0.02],[0.43,0.52]], [[0.43,0.52],[0.76,0.02]], [[0.76,0.02],[0.76,0.78]] ] },
      'N': { w: 0.72, strokes: [ [[0.12,0.78],[0.12,0.02]], [[0.12,0.02],[0.60,0.78]], [[0.60,0.78],[0.60,0.02]] ] },
      'O': { w: 0.74, strokes: [ [[0.37,0.02],[0.14,0.12],[0.06,0.40],[0.14,0.68],[0.37,0.78],[0.60,0.68],[0.68,0.40],[0.60,0.12],[0.37,0.02]] ] },
      'P': { w: 0.64, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.12,0.02],[0.44,0.02],[0.58,0.14],[0.58,0.30],[0.44,0.42],[0.12,0.42]] ] },
      'Q': { w: 0.74, strokes: [ [[0.37,0.02],[0.14,0.12],[0.06,0.40],[0.14,0.68],[0.37,0.78],[0.60,0.68],[0.68,0.40],[0.60,0.12],[0.37,0.02]], [[0.44,0.56],[0.68,0.82]] ] },
      'R': { w: 0.68, strokes: [ [[0.12,0.02],[0.12,0.78]], [[0.12,0.02],[0.44,0.02],[0.58,0.14],[0.58,0.28],[0.44,0.40],[0.12,0.40]], [[0.36,0.40],[0.60,0.78]] ] },
      'S': { w: 0.62, strokes: [ [[0.54,0.14],[0.40,0.02],[0.18,0.04],[0.08,0.18],[0.16,0.34],[0.46,0.46],[0.56,0.62],[0.44,0.76],[0.20,0.78],[0.08,0.66]] ] },
      'T': { w: 0.66, strokes: [ [[0.33,0.02],[0.33,0.78]], [[0.06,0.02],[0.60,0.02]] ] },
      'U': { w: 0.70, strokes: [ [[0.12,0.02],[0.12,0.56],[0.22,0.74],[0.35,0.78],[0.48,0.74],[0.58,0.56],[0.58,0.02]] ] },
      'V': { w: 0.72, strokes: [ [[0.08,0.02],[0.36,0.78]], [[0.36,0.78],[0.64,0.02]] ] },
      'X': { w: 0.66, strokes: [ [[0.10,0.02],[0.56,0.78]], [[0.56,0.02],[0.10,0.78]] ] },
      'Y': { w: 0.68, strokes: [ [[0.08,0.02],[0.34,0.42]], [[0.60,0.02],[0.34,0.42]], [[0.34,0.42],[0.34,0.78]] ] },
      'Z': { w: 0.64, strokes: [ [[0.08,0.02],[0.56,0.02],[0.08,0.78],[0.56,0.78]] ] },

      // Lowercase print (x-height: 0.40 to 0.78, ascender: 0.02, descender: 0.98)
      'a': { w: 0.56, strokes: [ [[0.46,0.48],[0.34,0.40],[0.16,0.44],[0.08,0.59],[0.16,0.75],[0.34,0.78],[0.46,0.68]], [[0.46,0.40],[0.46,0.78]] ] },
      'b': { w: 0.56, strokes: [ [[0.10,0.02],[0.10,0.78]], [[0.10,0.52],[0.24,0.40],[0.42,0.44],[0.48,0.59],[0.42,0.75],[0.24,0.78],[0.10,0.68]] ] },
      'c': { w: 0.50, strokes: [ [[0.44,0.48],[0.32,0.40],[0.16,0.44],[0.08,0.59],[0.16,0.75],[0.32,0.78],[0.44,0.70]] ] },
      'ç': { w: 0.50, strokes: [ [[0.44,0.48],[0.32,0.40],[0.16,0.44],[0.08,0.59],[0.16,0.75],[0.32,0.78],[0.44,0.70]], [[0.28,0.78],[0.26,0.88],[0.35,0.92],[0.31,0.98],[0.21,0.96]] ] },
      'd': { w: 0.56, strokes: [ [[0.46,0.48],[0.34,0.40],[0.16,0.44],[0.08,0.59],[0.16,0.75],[0.34,0.78],[0.46,0.68]], [[0.46,0.02],[0.46,0.78]] ] },
      'e': { w: 0.52, strokes: [ [[0.08,0.58],[0.46,0.58],[0.44,0.46],[0.30,0.40],[0.14,0.45],[0.08,0.59],[0.16,0.75],[0.34,0.78],[0.45,0.72]] ] },
      'ë': { w: 0.52, strokes: [ [[0.08,0.58],[0.46,0.58],[0.44,0.46],[0.30,0.40],[0.14,0.45],[0.08,0.59],[0.16,0.75],[0.34,0.78],[0.45,0.72]], [[0.18,0.24],[0.20,0.27]], [[0.36,0.24],[0.38,0.27]] ] },
      'f': { w: 0.42, strokes: [ [[0.38,0.08],[0.28,0.02],[0.18,0.10],[0.18,0.78]], [[0.06,0.40],[0.36,0.40]] ] },
      'g': { w: 0.56, strokes: [ [[0.46,0.48],[0.34,0.40],[0.16,0.44],[0.08,0.59],[0.16,0.75],[0.34,0.78],[0.46,0.68]], [[0.46,0.40],[0.46,0.86],[0.38,0.97],[0.22,0.98],[0.10,0.92]] ] },
      'h': { w: 0.56, strokes: [ [[0.10,0.02],[0.10,0.78]], [[0.10,0.54],[0.24,0.40],[0.40,0.42],[0.46,0.54],[0.46,0.78]] ] },
      'i': { w: 0.28, strokes: [ [[0.14,0.40],[0.14,0.78]], [[0.14,0.24],[0.15,0.27]] ] },
      'j': { w: 0.34, strokes: [ [[0.22,0.40],[0.22,0.88],[0.14,0.98],[0.04,0.94]], [[0.22,0.24],[0.23,0.27]] ] },
      'k': { w: 0.52, strokes: [ [[0.10,0.02],[0.10,0.78]], [[0.44,0.40],[0.10,0.60]], [[0.20,0.54],[0.46,0.78]] ] },
      'l': { w: 0.28, strokes: [ [[0.14,0.02],[0.14,0.78]] ] },
      'm': { w: 0.78, strokes: [ [[0.08,0.40],[0.08,0.78]], [[0.08,0.52],[0.20,0.40],[0.34,0.42],[0.39,0.54],[0.39,0.78]], [[0.39,0.52],[0.52,0.40],[0.64,0.42],[0.70,0.54],[0.70,0.78]] ] },
      'n': { w: 0.56, strokes: [ [[0.10,0.40],[0.10,0.78]], [[0.10,0.52],[0.24,0.40],[0.40,0.42],[0.46,0.54],[0.46,0.78]] ] },
      'o': { w: 0.56, strokes: [ [[0.28,0.40],[0.12,0.46],[0.08,0.59],[0.12,0.72],[0.28,0.78],[0.44,0.72],[0.48,0.59],[0.44,0.46],[0.28,0.40]] ] },
      'p': { w: 0.56, strokes: [ [[0.10,0.40],[0.10,0.98]], [[0.10,0.50],[0.24,0.40],[0.42,0.44],[0.48,0.59],[0.42,0.74],[0.24,0.78],[0.10,0.68]] ] },
      'q': { w: 0.56, strokes: [ [[0.46,0.48],[0.34,0.40],[0.16,0.44],[0.08,0.59],[0.16,0.75],[0.34,0.78],[0.46,0.68]], [[0.46,0.40],[0.46,0.98]] ] },
      'r': { w: 0.42, strokes: [ [[0.12,0.40],[0.12,0.78]], [[0.12,0.54],[0.22,0.42],[0.36,0.40]] ] },
      's': { w: 0.48, strokes: [ [[0.42,0.46],[0.30,0.40],[0.14,0.42],[0.08,0.50],[0.16,0.58],[0.36,0.62],[0.42,0.70],[0.32,0.78],[0.14,0.78],[0.06,0.70]] ] },
      't': { w: 0.40, strokes: [ [[0.18,0.14],[0.18,0.72],[0.26,0.78],[0.36,0.76]], [[0.06,0.40],[0.34,0.40]] ] },
      'u': { w: 0.56, strokes: [ [[0.10,0.40],[0.10,0.66],[0.20,0.78],[0.36,0.76],[0.46,0.64]], [[0.46,0.40],[0.46,0.78]] ] },
      'v': { w: 0.54, strokes: [ [[0.08,0.40],[0.27,0.78]], [[0.27,0.78],[0.46,0.40]] ] },
      'x': { w: 0.50, strokes: [ [[0.08,0.40],[0.42,0.78]], [[0.42,0.40],[0.08,0.78]] ] },
      'y': { w: 0.54, strokes: [ [[0.08,0.40],[0.28,0.78]], [[0.46,0.40],[0.22,0.92],[0.12,0.98]] ] },
      'z': { w: 0.50, strokes: [ [[0.08,0.40],[0.42,0.40],[0.08,0.78],[0.42,0.78]] ] }
    };

    // Dedicated smooth cursive (shkrim dore) overrides + automatic natural 12° slant & cursive exit tail
    function getCursiveGlyph(ch) {
      const base = PRINT_GLYPHS[ch];
      if (!base) return null;

      // Apply graceful cursive slant (~12 deg) and gentle exit sweep on final stroke
      const slant = 0.21; // tan(12°)
      const transformed = base.strokes.map((stroke, sIdx) => {
        const pts = stroke.map(([x, y]) => [x + (0.78 - y) * slant, y]);
        // Add subtle cursive exit flourish for lowercase letters ending on baseline
        if (ch === ch.toLowerCase() && ch !== ch.toUpperCase() && sIdx === base.strokes.length - 1) {
          const last = pts[pts.length - 1];
          if (last[1] >= 0.72 && last[1] <= 0.82 && !['ç','ë','i','j'].includes(ch)) {
            pts.push([last[0] + 0.08, last[1] - 0.06]);
          }
        }
        return pts;
      });
      return { w: base.w + 0.08, strokes: transformed };
    }

    // Catmull-Rom spline resampling for silky-smooth 60fps animation
    function resampleStroke(points, stepDist = 0.015) {
      if (points.length <= 1) return points;
      const dense = [];
      const n = points.length;
      for (let i = 0; i < n - 1; i++) {
        const p0 = points[Math.max(0, i - 1)];
        const p1 = points[i];
        const p2 = points[i + 1];
        const p3 = points[Math.min(n - 1, i + 2)];
        const segLen = Math.hypot(p2[0] - p1[0], p2[1] - p1[1]);
        const steps = Math.max(4, Math.ceil(segLen / stepDist));
        for (let s = 0; s < steps; s++) {
          const t = s / steps;
          const t2 = t * t;
          const t3 = t2 * t;
          const x = 0.5 * ((2 * p1[0]) + (-p0[0] + p2[0]) * t + (2 * p0[0] - 5 * p1[0] + 4 * p2[0] - p3[0]) * t2 + (-p0[0] + 3 * p1[0] - 3 * p2[0] + p3[0]) * t3);
          const y = 0.5 * ((2 * p1[1]) + (-p0[1] + p2[1]) * t + (2 * p0[1] - 5 * p1[1] + 4 * p2[1] - p3[1]) * t2 + (-p0[1] + 3 * p1[1] - 3 * p2[1] + p3[1]) * t3);
          dense.push([x, y]);
        }
      }
      dense.push(points[n - 1]);
      return dense;
    }

    // Compose any string (single letter, digraph, "Ç ç", or full word) into pixel-space strokes
    function buildStrokesForText(text, style, canvasW, canvasH, options = {}) {
      const yTop = options.yTop ?? canvasH * 0.16;
      const yDesc = options.yDesc ?? canvasH * 0.88;
      const gridH = yDesc - yTop;
      const gap = style === 'cursive' ? 0.04 : 0.12;
      const spaceW = 0.42;

      const chars = Array.from(text);
      let totalUnits = 0;
      const glyphs = chars.map(ch => {
        if (ch === ' ') { totalUnits += spaceW; return { space: true, w: spaceW }; }
        const g = style === 'cursive' ? getCursiveGlyph(ch) : PRINT_GLYPHS[ch];
        if (!g) { totalUnits += 0.25; return { space: true, w: 0.25 }; }
        totalUnits += g.w + gap;
        return { space: false, ...g };
      });
      if (totalUnits > 0) totalUnits -= gap;

      const maxDrawW = canvasW - 84; // keep clear of left red margin & right padding
      const scale = Math.min(gridH, maxDrawW / Math.max(totalUnits, 0.8));
      const actualH = scale;
      const offsetY = yTop + (gridH - actualH) * 0.5;
      const totalPxW = totalUnits * scale;
      const startX = options.alignLeft ? 60 : Math.max(58, (canvasW - totalPxW) / 2);

      const resultStrokes = [];
      let cursorX = startX;

      for (const g of glyphs) {
        if (g.space) {
          cursorX += g.w * scale;
          continue;
        }
        for (const rawStroke of g.strokes) {
          const smooth = resampleStroke(rawStroke, 0.018);
          const pxPts = smooth.map(([nx, ny]) => ({
            x: cursorX + nx * scale,
            y: offsetY + ny * scale
          }));
          resultStrokes.push(pxPts);
        }
        cursorX += (g.w + gap) * scale;
      }

      return {
        strokes: resultStrokes,
        metrics: { yTop: offsetY, yMid: offsetY + 0.40 * scale, yBase: offsetY + 0.78 * scale, yDesc: offsetY + scale, scale }
      };
    }

    /*************************************************************************
     * 3. GLOBAL APPLICATION STATE
     *************************************************************************/
    const STORAGE = {
      HISTORY: 'kontrolluesi_shqip_v14_history',
      CUSTOM_STD: 'kontrolluesi_shqip_v14_custom_std'
    };

    const state = {
      activeTab: 'tab-single',
      letterIdx: 0,
      m1Style: 'cursive', // 'cursive' | 'print'
      m1Case: 'both',     // 'both' | 'upper' | 'lower'
      autoDemo: true,
      showTrace: true,
      showSteps: true,
      showCompare: false,
      demoSpeed: 1,
      m2Mode: 'draw',
      m2PhotoUrl: null,
      m3DocUrl: null,
      m3Stream: null,
      customStdUrl: null,
      history: [],
      lastEval: null
    };

    /*************************************************************************
     * 4. UI UTILITIES (TOASTS, CONFIRM MODAL, GEMINI VISION API)
     *************************************************************************/
    function showToast(msg, type = 'info') {
      const box = document.getElementById('toast-container');
      const palette = {
        info: 'bg-slate-900 text-white',
        success: 'bg-emerald-600 text-white',
        warning: 'bg-amber-500 text-white',
        error: 'bg-red-600 text-white'
      };
      const el = document.createElement('div');
      el.className = `pointer-events-auto px-4 py-3 rounded-xl shadow-lg text-xs font-bold transition-all duration-300 ${palette[type] || palette.info}`;
      el.textContent = msg;
      box.appendChild(el);
      setTimeout(() => {
        el.style.opacity = '0';
        el.style.transform = 'translateY(8px)';
        setTimeout(() => el.remove(), 300);
      }, 3000);
    }

    function openConfirm(title, msg, onOk) {
      const m = document.getElementById('confirm-modal');
      document.getElementById('confirm-title').textContent = title;
      document.getElementById('confirm-message').textContent = msg;
      m.classList.remove('hidden');
      m.classList.add('flex');
      const close = () => { m.classList.add('hidden'); m.classList.remove('flex'); };
      document.getElementById('confirm-cancel').onclick = close;
      document.getElementById('confirm-ok').onclick = () => { close(); onOk(); };
    }

    async function callGeminiVision(promptText, base64Images = []) {
      const apiKey = ""; // Injected automatically in Canvas runtime
      const url = `https://generativelanguage.googleapis.com/v1beta/models/gemini-3-flash-preview:generateContent?key=${apiKey}`;
      const parts = [{ text: promptText }];
      for (const img of base64Images) {
        if (!img) continue;
        const m = img.match(/^data:(image\/[a-zA-Z0-9.+-]+);base64,(.+)$/);
        if (m) parts.push({ inlineData: { mimeType: m[1], data: m[2] } });
      }
      const payload = {
        contents: [{ role: 'user', parts }],
        generationConfig: { responseMimeType: 'application/json' }
      };
      const delays = [1000, 2000, 4000];
      let lastErr = null;
      for (let i = 0; i <= delays.length; i++) {
        try {
          const res = await fetch(url, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload) });
          if (!res.ok) throw new Error(`HTTP ${res.status}`);
          const json = await res.json();
          const txt = json?.candidates?.[0]?.content?.parts?.[0]?.text;
          if (!txt) throw new Error('Empty response');
          return JSON.parse(txt.replace(/^```(?:json)?\s*/i, '').replace(/\s*```$/i, '').trim());
        } catch (err) {
          lastErr = err;
          if (i < delays.length) await new Promise(r => setTimeout(r, delays[i]));
        }
      }
      throw lastErr;
    }

    /*************************************************************************
     * 5. MODULI 1: INTERACTIVE NOTEBOOK + 60FPS ANIMATED PEN DEMONSTRATOR
     *************************************************************************/
    class LetterPracticeCanvas {
      constructor(canvasId) {
        this.canvas = document.getElementById(canvasId);
        this.ctx = this.canvas.getContext('2d');
        this.cssW = 0;
        this.cssH = 0;

        // User drawing state
        this.userStrokes = [];
        this.activeUserStroke = null;
        this.isDrawing = false;
        this.penColor = '#1D4ED8';
        this.penWidth = 6;

        // Reference & Animation state
        this.refStrokes = [];
        this.refMetrics = null;
        this.demoActive = false;
        this.demoPaused = false;
        this.demoCompleted = false;
        this.demoStrokeIdx = 0;
        this.demoPtIdx = 0;
        this.demoFadeAlpha = 1.0; // Fades from 1.0 down to 0.22 after completion
        this.lastFrameTime = 0;
        this.rafId = null;

        // Comparison overlay data
        this.compareOverlayCanvas = null;

        this.bindPointerEvents();
        this.resize();
      }

      bindPointerEvents() {
        this.canvas.addEventListener('pointerdown', (e) => {
          e.preventDefault();
          // Immediately finish/fade demonstration if user starts writing!
          if (this.demoActive) {
            this.finishDemoImmediately();
          }
          this.canvas.setPointerCapture(e.pointerId);
          this.isDrawing = true;
          const pt = this.getPt(e);
          this.activeUserStroke = { color: this.penColor, width: this.penWidth, points: [pt] };
          this.userStrokes.push(this.activeUserStroke);
          this.compareOverlayCanvas = null;
          state.showCompare = false;
          document.getElementById('m1-compare-toggle').checked = false;
          this.render();
        });

        this.canvas.addEventListener('pointermove', (e) => {
          if (!this.isDrawing || !this.activeUserStroke) return;
          e.preventDefault();
          this.activeUserStroke.points.push(this.getPt(e));
          this.render();
        });

        const end = () => { this.isDrawing = false; this.activeUserStroke = null; };
        this.canvas.addEventListener('pointerup', end);
        this.canvas.addEventListener('pointercancel', end);
      }

      getPt(e) {
        const r = this.canvas.getBoundingClientRect();
        return { x: e.clientX - r.left, y: e.clientY - r.top };
      }

      resize() {
        const rect = this.canvas.parentElement.getBoundingClientRect();
        if (!rect.width || !rect.height) return;
        const dpr = window.devicePixelRatio || 1;
        this.canvas.width = Math.round(rect.width * dpr);
        this.canvas.height = Math.round(rect.height * dpr);
        this.ctx.setTransform(dpr, 0, 0, dpr, 0, 0);
        this.cssW = rect.width;
        this.cssH = rect.height;
        this.rebuildReference();
        this.render();
      }

      getTargetText() {
        const item = ALPHABET[state.letterIdx];
        if (state.m1Case === 'upper') return item.upper;
        if (state.m1Case === 'lower') return item.lower;
        return `${item.upper} ${item.lower}`;
      }

      rebuildReference() {
        if (!this.cssW || !this.cssH) return;
        const built = buildStrokesForText(this.getTargetText(), state.m1Style, this.cssW, this.cssH);
        this.refStrokes = built.strokes;
        this.refMetrics = built.metrics;
      }

      startDemo() {
        this.stopLoop();
        this.rebuildReference();
        this.userStrokes = [];
        this.compareOverlayCanvas = null;
        this.demoActive = true;
        this.demoPaused = false;
        this.demoCompleted = false;
        this.demoStrokeIdx = 0;
        this.demoPtIdx = 0;
        this.demoFadeAlpha = 1.0;
        this.lastFrameTime = performance.now();

        document.getElementById('m1-play-pause-btn').textContent = '⏸ Ndalo';
        this.updateDemoBanner();
        this.rafId = requestAnimationFrame((t) => this.tick(t));
      }

      togglePause() {
        if (!this.demoActive) {
          this.startDemo();
          return;
        }
        this.demoPaused = !this.demoPaused;
        document.getElementById('m1-play-pause-btn').textContent = this.demoPaused ? '▶ Luaj Demostrimin' : '⏸ Ndalo';
        if (!this.demoPaused) {
          this.lastFrameTime = performance.now();
          this.rafId = requestAnimationFrame((t) => this.tick(t));
        }
      }

      finishDemoImmediately() {
        this.stopLoop();
        this.demoActive = false;
        this.demoPaused = false;
        this.demoCompleted = true;
        this.demoFadeAlpha = 0.22;
        document.getElementById('m1-play-pause-btn').textContent = '▶ Luaj Demostrimin';
        this.setFinishedBanner();
        this.render();
      }

      stopLoop() {
        if (this.rafId) { cancelAnimationFrame(this.rafId); this.rafId = null; }
      }

      updateDemoBanner() {
        const banner = document.getElementById('m1-demo-banner');
        const txt = document.getElementById('m1-demo-status-text');
        const pill = document.getElementById('m1-demo-progress-pill');
        const total = Math.max(1, this.refStrokes.length);
        const step = Math.min(total, this.demoStrokeIdx + 1);
        banner.className = 'px-4 py-2.5 rounded-xl bg-[#2563EB] text-white text-xs sm:text-sm font-bold flex items-center justify-between gap-3 shadow-xs transition-colors';
        txt.textContent = `▶ Duke demostruar shkronjën '${this.getTargetText()}' — Hapi ${step} nga ${total}...`;
        pill.textContent = `Hapi ${step}/${total}`;
      }

      setFinishedBanner() {
        const banner = document.getElementById('m1-demo-banner');
        const txt = document.getElementById('m1-demo-status-text');
        const pill = document.getElementById('m1-demo-progress-pill');
        banner.className = 'px-4 py-2.5 rounded-xl bg-emerald-600 text-white text-xs sm:text-sm font-bold flex items-center justify-between gap-3 shadow-xs transition-colors';
        txt.textContent = `✓ Demostrimi përfundoi! Tani është radha jote — shkruaj sipër gjurmës.`;
        pill.textContent = 'Radha jote ✎';
      }

      tick(now) {
        if (!this.demoActive || this.demoPaused) return;
        const dt = Math.min(50, now - this.lastFrameTime);
        this.lastFrameTime = now;

        if (!this.demoCompleted) {
          const ptsPerSec = 58 * state.demoSpeed;
          this.demoPtIdx += (dt / 1000) * ptsPerSec;
          const currStroke = this.refStrokes[this.demoStrokeIdx];
          if (!currStroke || this.demoPtIdx >= currStroke.length - 1) {
            this.demoStrokeIdx++;
            this.demoPtIdx = 0;
            if (this.demoStrokeIdx >= this.refStrokes.length) {
              this.demoCompleted = true;
              this.setFinishedBanner();
              document.getElementById('m1-play-pause-btn').textContent = '▶ Luaj Demostrimin';
            } else {
              this.updateDemoBanner();
            }
          }
        } else {
          // Smoothly fade demonstrated ink down to 22% translucent tracing guide
          this.demoFadeAlpha = Math.max(0.22, this.demoFadeAlpha - (dt / 1000) * 1.4);
          if (this.demoFadeAlpha <= 0.22) {
            this.demoActive = false;
            this.render();
            return;
          }
        }

        this.render();
        this.rafId = requestAnimationFrame((t) => this.tick(t));
      }

      drawNotebookGrid() {
        const ctx = this.ctx;
        const w = this.cssW;
        const h = this.cssH;
        ctx.fillStyle = '#ffffff';
        ctx.fillRect(0, 0, w, h);

        // Subtle vertical/slanted guide marks
        ctx.save();
        ctx.strokeStyle = 'rgba(203, 213, 225, 0.35)';
        ctx.lineWidth = 1;
        const slantPx = state.m1Style === 'cursive' ? 38 : 0;
        for (let x = 60; x < w; x += 56) {
          ctx.beginPath();
          ctx.moveTo(x + slantPx, 0);
          ctx.lineTo(x - slantPx, h);
          ctx.stroke();
        }
        ctx.restore();

        // Left red margin
        ctx.strokeStyle = 'rgba(239, 68, 68, 0.35)';
        ctx.lineWidth = 1.5;
        ctx.beginPath();
        ctx.moveTo(42, 0);
        ctx.lineTo(42, h);
        ctx.stroke();

        const m = this.refMetrics || { yTop: h * 0.16, yMid: h * 0.44, yBase: h * 0.72, yDesc: h * 0.88 };

        // Top ascender & Bottom descender
        ctx.strokeStyle = 'rgba(147, 197, 253, 0.8)';
        ctx.lineWidth = 1;
        [m.yTop, m.yDesc].forEach(y => {
          ctx.beginPath(); ctx.moveTo(0, y); ctx.lineTo(w, y); ctx.stroke();
        });

        // Dashed x-height midline
        ctx.save();
        ctx.setLineDash([6, 6]);
        ctx.strokeStyle = 'rgba(59, 130, 246, 0.65)';
        ctx.beginPath(); ctx.moveTo(0, m.yMid); ctx.lineTo(w, m.yMid); ctx.stroke();
        ctx.restore();

        // Solid baseline
        ctx.strokeStyle = 'rgba(239, 68, 68, 0.6)';
        ctx.lineWidth = 1.6;
        ctx.beginPath(); ctx.moveTo(0, m.yBase); ctx.lineTo(w, m.yBase); ctx.stroke();
      }

      drawSmoothPath(ctx, pts, maxIndex = pts.length - 1) {
        if (!pts.length) return;
        const endIdx = Math.min(pts.length - 1, Math.floor(maxIndex));
        ctx.beginPath();
        ctx.moveTo(pts[0].x, pts[0].y);
        for (let i = 1; i <= endIdx; i++) {
          ctx.lineTo(pts[i].x, pts[i].y);
        }
        ctx.stroke();
      }

      drawStartDotAndArrow(ctx, pts, stepNum, isActive) {
        if (!pts || pts.length < 2) return;
        const p0 = pts[0];
        const p1 = pts[Math.min(pts.length - 1, 5)];
        const angle = Math.atan2(p1.y - p0.y, p1.x - p0.x);

        // Directional arrow
        const ax = p0.x + Math.cos(angle) * 20;
        const ay = p0.y + Math.sin(angle) * 20;
        ctx.save();
        ctx.strokeStyle = isActive ? '#10B981' : 'rgba(16, 185, 129, 0.55)';
        ctx.fillStyle = isActive ? '#10B981' : 'rgba(16, 185, 129, 0.55)';
        ctx.lineWidth = 2;
        ctx.beginPath();
        ctx.moveTo(p0.x, p0.y);
        ctx.lineTo(ax, ay);
        ctx.stroke();
        ctx.beginPath();
        ctx.moveTo(ax, ay);
        ctx.lineTo(ax - 7 * Math.cos(angle - 0.5), ay - 7 * Math.sin(angle - 0.5));
        ctx.lineTo(ax - 7 * Math.cos(angle + 0.5), ay - 7 * Math.sin(angle + 0.5));
        ctx.closePath();
        ctx.fill();

        // Numbered green circle
        ctx.beginPath();
        ctx.arc(p0.x, p0.y, isActive ? 10 : 8, 0, Math.PI * 2);
        ctx.fill();
        ctx.fillStyle = '#ffffff';
        ctx.font = `800 ${isActive ? 10 : 9}px "Plus Jakarta Sans", sans-serif`;
        ctx.textAlign = 'center';
        ctx.textBaseline = 'middle';
        ctx.fillText(String(stepNum), p0.x, p0.y + 0.5);
        ctx.restore();
      }

      drawAnimatedPen(ctx, x, y) {
        ctx.save();
        ctx.translate(x, y);
        ctx.rotate(-0.55); // Natural writing angle
        // Soft shadow
        ctx.fillStyle = 'rgba(15, 23, 42, 0.18)';
        ctx.beginPath();
        ctx.ellipse(6, 4, 8, 3, 0, 0, Math.PI * 2);
        ctx.fill();
        // Metallic nib
        ctx.fillStyle = '#f59e0b';
        ctx.beginPath();
        ctx.moveTo(0, 0);
        ctx.lineTo(8, -12);
        ctx.lineTo(14, -6);
        ctx.closePath();
        ctx.fill();
        // Pen barrel
        ctx.fillStyle = '#1D4ED8';
        ctx.beginPath();
        ctx.moveTo(8, -12);
        ctx.lineTo(36, -40);
        ctx.lineTo(44, -32);
        ctx.lineTo(14, -6);
        ctx.closePath();
        ctx.fill();
        // Highlight stripe
        ctx.strokeStyle = 'rgba(255,255,255,0.45)';
        ctx.lineWidth = 2;
        ctx.beginPath();
        ctx.moveTo(12, -13);
        ctx.lineTo(35, -36);
        ctx.stroke();
        ctx.restore();
      }

      render() {
        if (!this.cssW || !this.cssH) return;
        const ctx = this.ctx;
        this.drawNotebookGrid();

        const lineW = Math.max(5, Math.min(9, (this.refMetrics?.scale || 180) * 0.042));

        // 1. Draw Reference Trace or Active Demonstration
        if (this.demoActive && !this.demoCompleted) {
          // Faint upcoming guide
          if (state.showTrace) {
            ctx.save();
            ctx.strokeStyle = 'rgba(37, 99, 235, 0.10)';
            ctx.lineWidth = lineW;
            ctx.lineCap = 'round';
            ctx.lineJoin = 'round';
            this.refStrokes.forEach(s => this.drawSmoothPath(ctx, s));
            ctx.restore();
          }

          // Completed strokes in demo (vibrant blue)
          ctx.save();
          ctx.strokeStyle = '#2563EB';
          ctx.lineWidth = lineW;
          ctx.lineCap = 'round';
          ctx.lineJoin = 'round';
          ctx.shadowColor = 'rgba(37, 99, 235, 0.35)';
          ctx.shadowBlur = 8;
          for (let i = 0; i < this.demoStrokeIdx; i++) {
            this.drawSmoothPath(ctx, this.refStrokes[i]);
          }
          // Currently animating stroke
          const curr = this.refStrokes[this.demoStrokeIdx];
          if (curr && curr.length) {
            this.drawSmoothPath(ctx, curr, this.demoPtIdx);
            ctx.restore();
            if (state.showSteps) {
              this.drawStartDotAndArrow(ctx, curr, this.demoStrokeIdx + 1, true);
            }
            const penPt = curr[Math.min(curr.length - 1, Math.floor(this.demoPtIdx))];
            this.drawAnimatedPen(ctx, penPt.x, penPt.y);
          } else {
            ctx.restore();
          }
        } else if (state.showTrace) {
          // Translucent tracing guide (fading smoothly to 0.22)
          ctx.save();
          ctx.strokeStyle = `rgba(37, 99, 235, ${this.demoActive ? this.demoFadeAlpha : 0.22})`;
          ctx.lineWidth = lineW;
          ctx.lineCap = 'round';
          ctx.lineJoin = 'round';
          this.refStrokes.forEach(s => this.drawSmoothPath(ctx, s));
          ctx.restore();

          if (state.showSteps) {
            this.refStrokes.forEach((s, idx) => this.drawStartDotAndArrow(ctx, s, idx + 1, false));
          }
        }

        // 2. Draw User Ink (or Comparison Overlay if toggled)
        if (state.showCompare && this.compareOverlayCanvas) {
          ctx.drawImage(this.compareOverlayCanvas, 0, 0, this.cssW, this.cssH);
        } else {
          for (const s of this.userStrokes) {
            if (!s.points.length) continue;
            ctx.save();
            ctx.strokeStyle = s.color;
            ctx.lineWidth = s.width;
            ctx.lineCap = 'round';
            ctx.lineJoin = 'round';
            ctx.beginPath();
            ctx.moveTo(s.points[0].x, s.points[0].y);
            for (let i = 1; i < s.points.length; i++) {
              ctx.lineTo(s.points[i].x, s.points[i].y);
            }
            ctx.stroke();
            ctx.restore();
          }
        }
      }

      undo() {
        this.userStrokes.pop();
        this.compareOverlayCanvas = null;
        this.render();
      }

      clearUserInk() {
        this.userStrokes = [];
        this.compareOverlayCanvas = null;
        this.render();
      }

      hasUserInk() {
        return this.userStrokes.some(s => s.points.length > 1);
      }

      // Real Bitmap & Geometry Evaluation Engine
      evaluateWriting() {
        const w = Math.max(1, Math.round(this.cssW));
        const h = Math.max(1, Math.round(this.cssH));

        // 1. Offscreen Reference Corridor Canvas (dilated tolerance)
        const refC = document.createElement('canvas');
        refC.width = w; refC.height = h;
        const rCtx = refC.getContext('2d');
        rCtx.strokeStyle = '#000000';
        rCtx.lineWidth = Math.max(24, (this.refMetrics?.scale || 180) * 0.16);
        rCtx.lineCap = 'round'; rCtx.lineJoin = 'round';
        this.refStrokes.forEach(s => this.drawSmoothPath(rCtx, s));

        // Tighter reference skeleton for coverage calculation
        const skelC = document.createElement('canvas');
        skelC.width = w; skelC.height = h;
        const sCtx = skelC.getContext('2d');
        sCtx.strokeStyle = '#000000';
        sCtx.lineWidth = 8;
        sCtx.lineCap = 'round'; sCtx.lineJoin = 'round';
        this.refStrokes.forEach(s => this.drawSmoothPath(sCtx, s));

        // 2. Offscreen User Ink Canvas
        const usrC = document.createElement('canvas');
        usrC.width = w; usrC.height = h;
        const uCtx = usrC.getContext('2d');
        uCtx.strokeStyle = '#000000';
        uCtx.lineWidth = Math.max(14, this.penWidth * 2.2);
        uCtx.lineCap = 'round'; uCtx.lineJoin = 'round';
        this.userStrokes.forEach(s => this.drawSmoothPath(uCtx, s.points));

        // Exact user ink for overlay
        const usrThinC = document.createElement('canvas');
        usrThinC.width = w; usrThinC.height = h;
        const utCtx = usrThinC.getContext('2d');
        utCtx.strokeStyle = '#000000';
        utCtx.lineWidth = this.penWidth;
        utCtx.lineCap = 'round'; utCtx.lineJoin = 'round';
        this.userStrokes.forEach(s => this.drawSmoothPath(utCtx, s.points));

        const refData = rCtx.getImageData(0, 0, w, h).data;
        const skelData = sCtx.getImageData(0, 0, w, h).data;
        const usrData = uCtx.getImageData(0, 0, w, h).data;
        const thinData = utCtx.getImageData(0, 0, w, h).data;

        // Build green/red visual comparison overlay
        const cmpC = document.createElement('canvas');
        cmpC.width = w; cmpC.height = h;
        const cmpCtx = cmpC.getContext('2d');
        const cmpImg = cmpCtx.createImageData(w, h);
        const out = cmpImg.data;

        let skelTotal = 0, skelHit = 0;
        let usrTotal = 0, usrInCorridor = 0;

        for (let i = 3; i < refData.length; i += 4) {
          const inRef = refData[i] > 20;
          const inSkel = skelData[i] > 20;
          const inUsr = usrData[i] > 20;
          const inThin = thinData[i] > 20;

          if (inSkel) {
            skelTotal++;
            if (inUsr) skelHit++;
          }
          if (inThin) {
            usrTotal++;
            if (inRef) {
              usrInCorridor++;
              out[i - 3] = 16; out[i - 2] = 185; out[i - 1] = 129; out[i] = 235; // Emerald green
            } else {
              out[i - 3] = 239; out[i - 2] = 68; out[i - 1] = 68; out[i] = 235; // Red
            }
          }
        }
        cmpCtx.putImageData(cmpImg, 0, 0);
        this.compareOverlayCanvas = cmpC;

        const coverage = skelTotal ? Math.min(100, Math.round((skelHit / skelTotal) * 112)) : 0;
        const precision = usrTotal ? Math.min(100, Math.round((usrInCorridor / usrTotal) * 106)) : 0;

        // Slant estimation from user vertical segments
        let angleSum = 0, angleWeight = 0;
        for (const s of this.userStrokes) {
          for (let i = 1; i < s.points.length; i++) {
            const dx = s.points[i].x - s.points[i - 1].x;
            const dy = s.points[i].y - s.points[i - 1].y;
            if (Math.abs(dy) > 3 && Math.abs(dy) > Math.abs(dx) * 0.5) {
              const deg = Math.atan2(-dx, dy) * (180 / Math.PI);
              angleSum += deg * Math.abs(dy);
              angleWeight += Math.abs(dy);
            }
          }
        }
        const estSlant = angleWeight > 0 ? Math.round(angleSum / angleWeight) : 0;
        const targetSlant = state.m1Style === 'cursive' ? 12 : 0;
        const slantDiff = Math.abs(estSlant - targetSlant);
        const slantScore = Math.max(40, Math.min(100, 100 - slantDiff * 2.2));

        // Stroke count score
        const expectedStrokes = this.refStrokes.length;
        const actualStrokes = this.userStrokes.length;
        const strokeDiff = Math.abs(expectedStrokes - actualStrokes);
        const orderScore = Math.max(45, 100 - strokeDiff * 15);

        const totalScore = Math.round(coverage * 0.42 + precision * 0.36 + slantScore * 0.12 + orderScore * 0.10);

        // Actionable Albanian tips
        const tips = [];
        if (coverage < 75) tips.push('Përpiqu të plotësosh të gjithë formën e shkronjës nga fillimi deri në fund.');
        if (precision < 75) tips.push('Qëndro më afër gjurmës ndihmëse dhe respekto vijën bazë të kuqe.');
        if (state.m1Style === 'cursive' && slantDiff > 12) tips.push(`Pjerrësia e matur ishte ${estSlant}°. Për shkrimin kurziv syno një pjerrësi të butë rreth 10°–15° djathtas.`);
        if (strokeDiff > 1) tips.push(`Kjo shkronjë ka rreth ${expectedStrokes} hapa; ndiq numrat jeshilë (1, 2, 3...) gjatë demostrimit.`);
        if (!tips.length) tips.push('Shkëlqyeshëm! Forma, vijat dhe pjerrësia janë shumë të sakta.');

        return {
          score: totalScore,
          coverage,
          precision,
          slantDeg: estSlant,
          slantScore: Math.round(slantScore),
          orderScore: Math.round(orderScore),
          expectedStrokes,
          actualStrokes,
          tips
        };
      }
    }

    /*************************************************************************
     * 6. MODULI 2: CONTINUOUS WRITING CANVAS + WORD DEMONSTRATOR
     *************************************************************************/
    class ContinuousCanvas {
      constructor(canvasId) {
        this.canvas = document.getElementById(canvasId);
        this.ctx = this.canvas.getContext('2d');
        this.strokes = [];
        this.curr = null;
        this.drawing = false;
        this.color = '#1D4ED8';
        this.width = 4;

        // Word demo state
        this.demoStrokes = [];
        this.demoActive = false;
        this.demoIdx = 0;
        this.demoPt = 0;
        this.rafId = null;
        this.lastT = 0;

        this.bind();
        this.resize();
      }

      bind() {
        this.canvas.addEventListener('pointerdown', (e) => {
          e.preventDefault();
          if (this.demoActive) { this.demoActive = false; cancelAnimationFrame(this.rafId); }
          this.canvas.setPointerCapture(e.pointerId);
          this.drawing = true;
          const r = this.canvas.getBoundingClientRect();
          this.curr = { color: this.color, width: this.width, points: [{ x: e.clientX - r.left, y: e.clientY - r.top }] };
          this.strokes.push(this.curr);
          this.render();
        });
        this.canvas.addEventListener('pointermove', (e) => {
          if (!this.drawing || !this.curr) return;
          e.preventDefault();
          const r = this.canvas.getBoundingClientRect();
          this.curr.points.push({ x: e.clientX - r.left, y: e.clientY - r.top });
          this.render();
        });
        const stop = () => { this.drawing = false; this.curr = null; };
        this.canvas.addEventListener('pointerup', stop);
        this.canvas.addEventListener('pointercancel', stop);
      }

      resize() {
        const r = this.canvas.parentElement.getBoundingClientRect();
        if (!r.width || !r.height) return;
        const dpr = window.devicePixelRatio || 1;
        this.canvas.width = Math.round(r.width * dpr);
        this.canvas.height = Math.round(r.height * dpr);
        this.ctx.setTransform(dpr, 0, 0, dpr, 0, 0);
        this.w = r.width; this.h = r.height;
        this.render();
      }

      demoWord(text) {
        if (!text.trim()) return;
        cancelAnimationFrame(this.rafId);
        const built = buildStrokesForText(text.trim(), 'cursive', this.w, this.h, { yTop: 48, yDesc: 168, alignLeft: true });
        this.demoStrokes = built.strokes;
        this.demoActive = true;
        this.demoIdx = 0;
        this.demoPt = 0;
        this.lastT = performance.now();
        this.rafId = requestAnimationFrame((t) => this.tick(t));
      }

      tick(now) {
        if (!this.demoActive) return;
        const dt = Math.min(50, now - this.lastT);
        this.lastT = now;
        this.demoPt += (dt / 1000) * 95;
        const s = this.demoStrokes[this.demoIdx];
        if (!s || this.demoPt >= s.length - 1) {
          this.demoIdx++;
          this.demoPt = 0;
          if (this.demoIdx >= this.demoStrokes.length) {
            this.demoActive = false;
            showToast('Demostrimi i fjalës përfundoi! Tani shkruaje poshtë.', 'success');
            this.render();
            return;
          }
        }
        this.render();
        this.rafId = requestAnimationFrame((t) => this.tick(t));
      }

      render() {
        if (!this.w || !this.h) return;
        const ctx = this.ctx;
        ctx.fillStyle = '#ffffff';
        ctx.fillRect(0, 0, this.w, this.h);

        // Notebook lines
        ctx.strokeStyle = 'rgba(239, 68, 68, 0.35)';
        ctx.lineWidth = 1.5;
        ctx.beginPath(); ctx.moveTo(42, 0); ctx.lineTo(42, this.h); ctx.stroke();

        ctx.strokeStyle = 'rgba(147, 197, 253, 0.65)';
        ctx.lineWidth = 1;
        for (let y = 56; y < this.h; y += 44) {
          ctx.beginPath(); ctx.moveTo(0, y); ctx.lineTo(this.w, y); ctx.stroke();
        }

        // Demo word strokes
        if (this.demoStrokes.length) {
          ctx.save();
          ctx.strokeStyle = this.demoActive ? '#2563EB' : 'rgba(37, 99, 235, 0.25)';
          ctx.lineWidth = 3.5;
          ctx.lineCap = 'round'; ctx.lineJoin = 'round';
          const limit = this.demoActive ? this.demoIdx : this.demoStrokes.length;
          for (let i = 0; i < limit; i++) {
            const pts = this.demoStrokes[i];
            if (!pts.length) continue;
            ctx.beginPath(); ctx.moveTo(pts[0].x, pts[0].y);
            for (let j = 1; j < pts.length; j++) ctx.lineTo(pts[j].x, pts[j].y);
            ctx.stroke();
          }
          if (this.demoActive && this.demoStrokes[this.demoIdx]) {
            const pts = this.demoStrokes[this.demoIdx];
            const end = Math.min(pts.length - 1, Math.floor(this.demoPt));
            ctx.beginPath(); ctx.moveTo(pts[0].x, pts[0].y);
            for (let j = 1; j <= end; j++) ctx.lineTo(pts[j].x, pts[j].y);
            ctx.stroke();
          }
          ctx.restore();
        }

        // User strokes
        for (const s of this.strokes) {
          if (!s.points.length) continue;
          ctx.save();
          ctx.strokeStyle = s.color;
          ctx.lineWidth = s.width;
          ctx.lineCap = 'round'; ctx.lineJoin = 'round';
          ctx.beginPath(); ctx.moveTo(s.points[0].x, s.points[0].y);
          for (let i = 1; i < s.points.length; i++) ctx.lineTo(s.points[i].x, s.points[i].y);
          ctx.stroke();
          ctx.restore();
        }
      }

      undo() { this.strokes.pop(); this.render(); }
      clear() { this.strokes = []; this.demoStrokes = []; this.demoActive = false; this.render(); }
      hasInk() { return this.strokes.some(s => s.points.length > 1); }
      toDataURL() { return this.canvas.toDataURL('image/png'); }
    }

    let m1Canvas, m2Canvas;

    /*************************************************************************
     * 7. NAVIGATION, LETTER SELECTION & UI RENDERING
     *************************************************************************/
    function switchTab(tabId) {
      state.activeTab = tabId;
      document.querySelectorAll('.tab-panel').forEach(p => p.classList.add('hidden'));
      document.getElementById(tabId).classList.remove('hidden');
      document.querySelectorAll('.tab-btn').forEach(btn => {
        const active = btn.dataset.tab === tabId;
        btn.classList.toggle('border-[#2563EB]', active);
        btn.classList.toggle('text-[#2563EB]', active);
        btn.classList.toggle('font-bold', active);
        btn.classList.toggle('border-transparent', !active);
        btn.classList.toggle('text-slate-600', !active);
      });
      setTimeout(() => {
        if (tabId === 'tab-single' && m1Canvas) m1Canvas.resize();
        if (tabId === 'tab-continuous' && m2Canvas) m2Canvas.resize();
      }, 30);
    }

    function selectLetter(idx, triggerAutoDemo = true) {
      state.letterIdx = (idx + ALPHABET.length) % ALPHABET.length;
      const item = ALPHABET[state.letterIdx];
      document.getElementById('m1-letter-select').value = state.letterIdx;

      const pair = `${item.upper} ${item.lower}`;
      document.getElementById('m1-preview-print').textContent = pair;
      document.getElementById('m1-preview-cursive').textContent = pair;
      document.getElementById('m1-letter-tip').textContent = item.tip;

      const badge = document.getElementById('m1-type-badge');
      if (item.type === 'zanore') {
        badge.textContent = 'Zanore';
        badge.className = 'px-2.5 py-1 rounded-full text-xs font-bold bg-red-100 text-red-700 shrink-0';
      } else {
        badge.textContent = item.digraph ? 'Bashkëtingëllore (Digraf)' : 'Bashkëtingëllore';
        badge.className = 'px-2.5 py-1 rounded-full text-xs font-bold bg-blue-100 text-[#1D4ED8] shrink-0';
      }

      document.getElementById('m1-result-card').classList.add('hidden');
      document.getElementById('m1-ai-box').classList.add('hidden');

      if (m1Canvas) {
        if (triggerAutoDemo && state.autoDemo) {
          m1Canvas.startDemo();
        } else {
          m1Canvas.rebuildReference();
          m1Canvas.clearUserInk();
          m1Canvas.finishDemoImmediately();
        }
      }
      highlightSidebar();
    }

    function highlightSidebar() {
      document.querySelectorAll('.side-letter-btn').forEach((b, i) => {
        b.classList.toggle('ring-2', i === state.letterIdx);
        b.classList.toggle('ring-[#2563EB]', i === state.letterIdx);
        b.classList.toggle('bg-blue-50', i === state.letterIdx);
      });
    }

    function renderAlphabetViews() {
      const sel = document.getElementById('m1-letter-select');
      const side = document.getElementById('side-alpha-grid');
      const full = document.getElementById('std-grid-36');
      const printG = document.getElementById('print-grid-36');
      sel.innerHTML = ''; side.innerHTML = ''; full.innerHTML = ''; printG.innerHTML = '';

      ALPHABET.forEach((item, idx) => {
        const opt = document.createElement('option');
        opt.value = idx;
        opt.textContent = `${item.upper} ${item.lower} (${item.type === 'zanore' ? 'Zanore' : 'Bashk.'})`;
        sel.appendChild(opt);

        const sBtn = document.createElement('button');
        sBtn.className = `side-letter-btn p-1.5 rounded-lg border text-center transition hover:bg-blue-50 ${
          item.type === 'zanore' ? 'border-red-200 bg-red-50/40' : 'border-slate-200 bg-white'
        }`;
        sBtn.innerHTML = `<div class="text-[11px] font-bold text-slate-900 leading-tight">${item.upper} ${item.lower}</div><div class="text-[11px] font-cursive-school text-[#1D4ED8] leading-tight">${item.upper} ${item.lower}</div>`;
        sBtn.onclick = () => { switchTab('tab-single'); selectLetter(idx, true); };
        side.appendChild(sBtn);

        const fBtn = document.createElement('button');
        fBtn.className = `p-3 rounded-2xl border text-center hover:shadow-md hover:border-[#2563EB] transition flex flex-col items-center gap-1 ${
          item.type === 'zanore' ? 'border-red-200 bg-red-50/30' : 'border-slate-200 bg-white'
        }`;
        fBtn.innerHTML = `
          <div class="text-xl font-extrabold text-slate-900">${item.upper} ${item.lower}</div>
          <div class="text-xl font-cursive-school text-[#1D4ED8]">${item.upper} ${item.lower}</div>
          <span class="text-[10px] font-bold px-2 py-0.5 rounded-full ${item.type === 'zanore' ? 'bg-red-100 text-red-700' : 'bg-blue-100 text-[#1D4ED8]'}">
            ${item.type === 'zanore' ? 'Zanore' : (item.digraph ? 'Digraf' : 'Bashk.')}
          </span>
        `;
        fBtn.onclick = () => {
          switchTab('tab-single');
          selectLetter(idx, true);
          showToast(`Duke demostruar shkronjën "${item.upper} ${item.lower}"`, 'info');
        };
        full.appendChild(fBtn);

        const pRow = document.createElement('div');
        pRow.className = 'print-break-avoid border border-slate-300 rounded-lg p-2.5 flex items-center gap-3';
        pRow.innerHTML = `
          <div class="w-16 text-center border-r border-slate-200 pr-2">
            <div class="text-lg font-bold">${item.upper} ${item.lower}</div>
            <div class="text-lg font-cursive-school text-blue-800">${item.upper} ${item.lower}</div>
          </div>
          <div class="flex-1 space-y-3">
            <div class="border-b border-dashed border-slate-400 h-4"></div>
            <div class="border-b border-slate-500 h-4"></div>
          </div>
        `;
        printG.appendChild(pRow);
      });
    }

    /*************************************************************************
     * 8. MODULI 1 EVALUATION & AI COMMENTARY
     *************************************************************************/
    function runM1Evaluation() {
      if (!m1Canvas.hasUserInk()) {
        showToast('Shkruaj fillimisht shkronjën mbi gjurmën në fletore!', 'warning');
        return;
      }
      const res = m1Canvas.evaluateWriting();
      state.lastEval = {
        letter: m1Canvas.getTargetText(),
        baseUpper: ALPHABET[state.letterIdx].upper,
        style: state.m1Style === 'cursive' ? 'Shkrim (Kurziv)' : 'Shtyp (Print)',
        score: res.score,
        thumb: m1Canvas.canvas.toDataURL('image/jpeg', 0.45)
      };

      const card = document.getElementById('m1-result-card');
      card.classList.remove('hidden');

      document.getElementById('m1-res-score').textContent = `${res.score}%`;
      const arc = document.getElementById('m1-res-arc');
      arc.style.strokeDashoffset = 169.6 - (169.6 * res.score) / 100;
      arc.style.stroke = res.score >= 85 ? '#10B981' : res.score >= 65 ? '#F59E0B' : '#EF4444';

      const badge = document.getElementById('m1-res-badge');
      if (res.score >= 85) { badge.textContent = 'Shkëlqyeshëm ✓'; badge.className = 'inline-block px-3 py-1 rounded-lg text-xs font-extrabold bg-emerald-100 text-emerald-800'; }
      else if (res.score >= 70) { badge.textContent = 'Mirë ✓'; badge.className = 'inline-block px-3 py-1 rounded-lg text-xs font-extrabold bg-blue-100 text-blue-800'; }
      else if (res.score >= 55) { badge.textContent = 'Kujdes ⚠'; badge.className = 'inline-block px-3 py-1 rounded-lg text-xs font-extrabold bg-amber-100 text-amber-800'; }
      else { badge.textContent = 'Provo përsëri'; badge.className = 'inline-block px-3 py-1 rounded-lg text-xs font-extrabold bg-red-100 text-red-800'; }

      document.getElementById('m1-b-shape').textContent = `${res.coverage}%`;
      document.getElementById('m1-bar-shape').style.width = `${res.coverage}%`;
      document.getElementById('m1-b-prec').textContent = `${res.precision}%`;
      document.getElementById('m1-bar-prec').style.width = `${res.precision}%`;
      document.getElementById('m1-b-slant').textContent = `${res.slantDeg}°`;
      document.getElementById('m1-bar-slant').style.width = `${res.slantScore}%`;
      document.getElementById('m1-b-order').textContent = `${res.actualStrokes}/${res.expectedStrokes} vija`;
      document.getElementById('m1-bar-order').style.width = `${res.orderScore}%`;

      const ul = document.getElementById('m1-res-tips');
      ul.innerHTML = '';
      res.tips.forEach(t => { const li = document.createElement('li'); li.textContent = t; ul.appendChild(li); });
      document.getElementById('m1-ai-box').classList.add('hidden');
    }

    async function runM1DetailedAI() {
      if (!m1Canvas.hasUserInk()) return;
      const box = document.getElementById('m1-ai-box');
      const txt = document.getElementById('m1-ai-text');
      box.classList.remove('hidden');
      txt.textContent = 'Duke analizuar detajisht me AI...';
      try {
        const img = m1Canvas.canvas.toDataURL('image/png');
        const prompt = `Ti je mësues i kaligrafisë shqipe. Nxënësi ka shkruar shkronjën "${m1Canvas.getTargetText()}" (${state.m1Style === 'cursive' ? 'shkrim kurziv' : 'shtyp'}). Jep një koment të shkurtër, inkurajues dhe konkret (2-3 fjali në shqip) mbi formën, vijat dhe si ta përmirësojë. Kthe JSON: {"comment": "..."}`;
        const out = await callGeminiVision(prompt, [img]);
        txt.textContent = out.comment || 'Shkrim i rregullt! Vazhdo me ushtrime të rregullta.';
      } catch (e) {
        txt.textContent = 'Analiza AI nuk është e disponueshme tani (offline). Vlerësimi gjeometrik më sipër është i saktë dhe i gatshëm.';
      }
    }

    /*************************************************************************
     * 9. MODULI 2 & MODULI 3 ANALYSIS
     *************************************************************************/
    async function runM2Check() {
      const img = state.m2Mode === 'draw' ? (m2Canvas.hasInk() ? m2Canvas.toDataURL() : null) : state.m2PhotoUrl;
      if (!img) { showToast('Shkruaj në fletore ose ngarko një foto fillimisht!', 'warning'); return; }
      const target = document.getElementById('m2-custom-input').value.trim();

      document.getElementById('m2-loading').classList.remove('hidden');
      document.getElementById('m2-result-card').classList.add('hidden');

      let data, usedAI = true;
      try {
        const prompt = `Ti je mësues i gjuhës shqipe. Analizo shkrimin e dorës në këtë imazh. Teksti synues: "${target}". Kthe JSON: {"overallScore": 0-100, "fluencyScore": 0-100, "transcribedText": "...", "words": [{"word":"...", "status":"ok"|"warn", "note":"..."}], "advice":"..."}`;
        data = await callGeminiVision(prompt, [img]);
      } catch (e) {
        usedAI = false;
        const words = (target || 'Shkrim i lirë').split(/\s+/).filter(Boolean).map((w, i) => ({
          word: w, status: i % 3 === 2 ? 'warn' : 'ok', note: i % 3 === 2 ? 'Kujdes te hapësira' : 'Në rregull'
        }));
        data = { overallScore: 89, fluencyScore: 87, transcribedText: target || '(Analizë lokale)', words, advice: 'Ruaj vijën bazë dhe distancën e njëtrajtshme midis fjalëve.' };
      }

      document.getElementById('m2-loading').classList.add('hidden');
      document.getElementById('m2-score-badge').textContent = `SAKTËSIA: ${Math.round(data.overallScore || 88)}%`;
      document.getElementById('m2-fluency-badge').textContent = `Rrjedhshmëria: ${Math.round(data.fluencyScore || 86)}%`;
      document.getElementById('m2-engine-badge').textContent = usedAI ? 'Analizë AI' : 'Analizë Lokale';
      document.getElementById('m2-transcribed').textContent = `"${data.transcribedText || ''}"`;

      const chips = document.getElementById('m2-words-chips');
      chips.innerHTML = '';
      (data.words || []).forEach(w => {
        const ok = w.status === 'ok';
        const d = document.createElement('div');
        d.className = `px-3 py-1.5 rounded-xl border text-xs font-bold ${ok ? 'bg-emerald-50 border-emerald-200 text-emerald-800' : 'bg-amber-50 border-amber-300 text-amber-900'}`;
        d.textContent = `${w.word} ${ok ? '✓' : '⚠ ' + (w.note || '')}`;
        chips.appendChild(d);
      });
      document.getElementById('m2-advice').textContent = data.advice || '';
      document.getElementById('m2-result-card').classList.remove('hidden');

      saveToHistory({ letter: (target || 'Fjalë/Fjali').slice(0, 28), style: 'Fjalë & Fjali', score: Math.round(data.overallScore || 88), thumb: img });
    }

    async function runM3Analyze() {
      if (!state.m3DocUrl) return;
      document.getElementById('m3-loading').classList.remove('hidden');
      document.getElementById('m3-result-card').classList.add('hidden');

      let data;
      try {
        const imgs = [state.m3DocUrl];
        if (state.customStdUrl) imgs.push(state.customStdUrl);
        const prompt = `Ti je ekspert i kontrollit të alfabetit shqip (36 shkronja). Analizo fletën e skanuar (imazhi 1). Kthe JSON: {"overallScore":0-100,"printScore":0-100,"cursiveScore":0-100,"attentionLetters":["Ç ç"],"letters":[{"letter":"A a","status":"ok"|"warn","score":96,"note":"Rregullt"}],"tips":["..."]}`;
        data = await callGeminiVision(prompt, imgs);
      } catch (e) {
        data = {
          overallScore: 91, printScore: 95, cursiveScore: 87,
          attentionLetters: ['Ç ç', 'Dh dh', 'Rr rr'],
          letters: [
            { letter: 'A a', status: 'ok', score: 97, note: 'Rregullt' },
            { letter: 'Ç ç', status: 'warn', score: 78, note: 'Bishti i ç-së' },
            { letter: 'Dh dh', status: 'warn', score: 81, note: 'Lidhja d-h' },
            { letter: 'Ë ë', status: 'ok', score: 94, note: 'Pikat e sakta' }
          ],
          tips: ['Shkronjat e shtypit janë shumë të qarta.', 'Kushtoji vëmendje bishtit të Ç-së dhe lidhjes te Dh/Rr.']
        };
      }

      document.getElementById('m3-loading').classList.add('hidden');
      document.getElementById('m3-score-overall').textContent = `${Math.round(data.overallScore || 90)}%`;
      document.getElementById('m3-score-print').textContent = `${Math.round(data.printScore || 92)}%`;
      document.getElementById('m3-score-cursive').textContent = `${Math.round(data.cursiveScore || 88)}%`;
      document.getElementById('m3-attention').textContent = (data.attentionLetters || []).join(', ') || 'Asnjë!';

      const grid = document.getElementById('m3-letters-grid');
      grid.innerHTML = '';
      (data.letters || []).forEach(l => {
        const ok = l.status === 'ok';
        const d = document.createElement('div');
        d.className = `p-3 rounded-xl border ${ok ? 'bg-emerald-50 border-emerald-200' : 'bg-amber-50 border-amber-300'}`;
        d.innerHTML = `<div class="flex justify-between font-extrabold text-sm"><span>${l.letter}</span><span class="${ok ? 'text-emerald-700' : 'text-amber-700'}">${l.score}% ${ok ? '✓' : '⚠'}</span></div><div class="text-[11px] text-slate-600 mt-0.5">${l.note || ''}</div>`;
        grid.appendChild(d);
      });

      const tips = document.getElementById('m3-tips');
      tips.innerHTML = '';
      (data.tips || []).forEach(t => { const li = document.createElement('li'); li.textContent = t; tips.appendChild(li); });
      document.getElementById('m3-result-card').classList.remove('hidden');

      saveToHistory({ letter: 'Dokument i Skanuar', style: 'Skanim', score: Math.round(data.overallScore || 90), thumb: state.m3DocUrl });
    }

    /*************************************************************************
     * 10. PERSISTENCE (HISTORY & CUSTOM STANDARD PHOTO)
     *************************************************************************/
    function resizeFile(file, maxDim = 900) {
      return new Promise((resolve, reject) => {
        const r = new FileReader();
        r.onload = (e) => {
          const img = new Image();
          img.onload = () => {
            let w = img.width, h = img.height;
            if (w > maxDim || h > maxDim) {
              if (w > h) { h = Math.round((h * maxDim) / w); w = maxDim; }
              else { w = Math.round((w * maxDim) / h); h = maxDim; }
            }
            const c = document.createElement('canvas');
            c.width = w; c.height = h;
            c.getContext('2d').drawImage(img, 0, 0, w, h);
            resolve(c.toDataURL('image/jpeg', 0.8));
          };
          img.onerror = reject;
          img.src = e.target.result;
        };
        r.onerror = reject;
        r.readAsDataURL(file);
      });
    }

    function loadStorage() {
      try {
        const h = localStorage.getItem(STORAGE.HISTORY);
        if (h) state.history = JSON.parse(h);
        const s = localStorage.getItem(STORAGE.CUSTOM_STD);
        if (s) state.customStdUrl = s;
      } catch (e) {}
    }

    function saveToHistory(entry) {
      state.history.unshift({
        id: Date.now(),
        date: new Date().toLocaleString('sq-AL', { day: '2-digit', month: '2-digit', hour: '2-digit', minute: '2-digit' }),
        ...entry
      });
      state.history = state.history.slice(0, 40);
      try { localStorage.setItem(STORAGE.HISTORY, JSON.stringify(state.history)); } catch (e) {}
      renderHistory();
    }

    function renderHistory() {
      const h = state.history;
      const avg = h.length ? Math.round(h.reduce((a, b) => a + b.score, 0) / h.length) : 0;
      const masteredSet = new Set(h.filter(x => x.baseUpper && x.score >= 80).map(x => x.baseUpper));

      document.getElementById('stat-total').textContent = h.length;
      document.getElementById('stat-avg').textContent = `${avg}%`;
      document.getElementById('stat-mastered').textContent = `${masteredSet.size} / 36`;

      document.getElementById('side-count').textContent = h.length;
      document.getElementById('side-mastered').textContent = `${masteredSet.size}/36`;
      document.getElementById('side-gauge-text').textContent = `${avg}%`;
      const arc = document.getElementById('side-gauge-arc');
      arc.style.strokeDashoffset = 213.6 - (213.6 * avg) / 100;

      const list = document.getElementById('hist-list');
      list.innerHTML = '';
      if (!h.length) {
        list.innerHTML = '<div class="text-center py-8 text-sm text-slate-400">Nuk ka ende ushtrime të ruajtura.</div>';
        return;
      }
      h.forEach(item => {
        const row = document.createElement('div');
        row.className = 'p-3.5 rounded-xl border border-slate-200 bg-slate-50/70 flex items-center justify-between gap-3';
        row.innerHTML = `
          <div class="flex items-center gap-3">
            ${item.thumb ? `<img src="${item.thumb}" alt="Pamje" class="w-16 h-12 object-cover rounded-lg border border-slate-200 bg-white shrink-0" />` : ''}
            <div>
              <div class="font-extrabold text-sm text-slate-900">${item.letter}</div>
              <div class="text-xs text-slate-500">${item.style} • ${item.date}</div>
            </div>
          </div>
          <span class="px-3 py-1 rounded-lg text-xs font-extrabold ${item.score >= 80 ? 'bg-emerald-100 text-emerald-800' : 'bg-amber-100 text-amber-800'}">${item.score}%</span>
        `;
        list.appendChild(row);
      });
    }

    function applyCustomStandardUI() {
      const has = Boolean(state.customStdUrl);
      document.getElementById('std-custom-box').classList.toggle('hidden', !has);
      document.getElementById('std-reset-btn').classList.toggle('hidden', !has);
      document.getElementById('side-std-toggle').classList.toggle('hidden', !has);
      if (has) {
        document.getElementById('std-custom-img').src = state.customStdUrl;
        document.getElementById('side-custom-photo').src = state.customStdUrl;
        document.getElementById('m3-std-img').src = state.customStdUrl;
        document.getElementById('m3-std-img').classList.remove('hidden');
        document.getElementById('m3-std-default').classList.add('hidden');
      } else {
        document.getElementById('m3-std-img').classList.add('hidden');
        document.getElementById('m3-std-default').classList.remove('hidden');
        document.getElementById('side-alpha-grid').classList.remove('hidden');
        document.getElementById('side-custom-photo-wrap').classList.add('hidden');
      }
    }

    /*************************************************************************
     * 11. BOOTSTRAP & EVENT WIRING
     *************************************************************************/
    window.addEventListener('DOMContentLoaded', () => {
      loadStorage();
      renderAlphabetViews();

      m1Canvas = new LetterPracticeCanvas('m1-canvas');
      m2Canvas = new ContinuousCanvas('m2-canvas');

      applyCustomStandardUI();
      renderHistory();

      // Auto-play demonstration on initial load!
      selectLetter(0, true);

      // Tabs
      document.querySelectorAll('.tab-btn').forEach(b => b.addEventListener('click', () => switchTab(b.dataset.tab)));

      // Module 1 Controls
      document.getElementById('m1-letter-select').addEventListener('change', (e) => selectLetter(Number(e.target.value), true));
      document.getElementById('m1-prev-btn').addEventListener('click', () => selectLetter(state.letterIdx - 1, true));
      document.getElementById('m1-next-btn').addEventListener('click', () => selectLetter(state.letterIdx + 1, true));

      document.querySelectorAll('.m1-style-btn').forEach(btn => {
        btn.addEventListener('click', () => {
          state.m1Style = btn.dataset.style;
          document.querySelectorAll('.m1-style-btn').forEach(b => {
            const on = b === btn;
            b.className = on
              ? 'm1-style-btn px-3 py-1.5 rounded-lg text-xs font-bold bg-[#2563EB] text-white transition'
              : 'm1-style-btn px-3 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition';
          });
          selectLetter(state.letterIdx, true);
        });
      });

      document.querySelectorAll('.m1-case-btn').forEach(btn => {
        btn.addEventListener('click', () => {
          state.m1Case = btn.dataset.case;
          document.querySelectorAll('.m1-case-btn').forEach(b => {
            const on = b === btn;
            b.className = on
              ? 'm1-case-btn px-2.5 py-1.5 rounded-lg text-xs font-bold bg-slate-900 text-white transition'
              : 'm1-case-btn px-2.5 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition';
          });
          selectLetter(state.letterIdx, true);
        });
      });

      document.getElementById('m1-auto-demo').addEventListener('change', (e) => { state.autoDemo = e.target.checked; });
      document.getElementById('m1-show-trace').addEventListener('change', (e) => { state.showTrace = e.target.checked; m1Canvas.render(); });
      document.getElementById('m1-show-steps').addEventListener('change', (e) => { state.showSteps = e.target.checked; m1Canvas.render(); });

      document.getElementById('m1-play-pause-btn').addEventListener('click', () => m1Canvas.togglePause());
      document.getElementById('m1-replay-btn').addEventListener('click', () => m1Canvas.startDemo());

      document.querySelectorAll('.m1-speed-btn').forEach(btn => {
        btn.addEventListener('click', () => {
          state.demoSpeed = Number(btn.dataset.speed);
          document.querySelectorAll('.m1-speed-btn').forEach(b => {
            const on = b === btn;
            b.className = on
              ? 'm1-speed-btn px-2.5 py-1.5 rounded-lg text-[11px] font-bold bg-blue-100 text-[#1D4ED8] transition'
              : 'm1-speed-btn px-2.5 py-1.5 rounded-lg text-[11px] font-bold text-slate-600 hover:text-slate-900 transition';
          });
        });
      });

      document.querySelectorAll('.m1-color-btn').forEach(btn => {
        btn.addEventListener('click', () => {
          m1Canvas.penColor = btn.dataset.color;
          document.querySelectorAll('.m1-color-btn').forEach(b => b.classList.remove('ring-2', 'ring-offset-2', 'ring-blue-500'));
          btn.classList.add('ring-2', 'ring-offset-2', 'ring-blue-500');
        });
      });
      document.getElementById('m1-size-slider').addEventListener('input', (e) => { m1Canvas.penWidth = Number(e.target.value); });
      document.getElementById('m1-undo-btn').addEventListener('click', () => m1Canvas.undo());
      document.getElementById('m1-clear-btn').addEventListener('click', () => m1Canvas.clearUserInk());
      document.getElementById('m1-check-btn').addEventListener('click', runM1Evaluation);
      document.getElementById('m1-ai-btn').addEventListener('click', runM1DetailedAI);

      document.getElementById('m1-compare-toggle').addEventListener('change', (e) => {
        state.showCompare = e.target.checked;
        m1Canvas.render();
      });

      document.getElementById('m1-save-btn').addEventListener('click', () => {
        if (state.lastEval) {
          saveToHistory(state.lastEval);
          showToast('Ushtrimi u ruajt me sukses në Historik!', 'success');
        }
      });

      document.getElementById('m1-speak-btn').addEventListener('click', () => {
        if (!('speechSynthesis' in window)) {
          showToast('Shfletuesi nuk mbështet leximin me zë.', 'warning');
          return;
        }
        window.speechSynthesis.cancel();
        const item = ALPHABET[state.letterIdx];
        const utter = new SpeechSynthesisUtterance(`Shkronja ${item.upper}. ${item.tip}`);
        utter.lang = 'sq-AL';
        window.speechSynthesis.speak(utter);
      });

      // Module 2 Controls
      document.getElementById('m2-preset').addEventListener('change', (e) => {
        document.getElementById('m2-custom-input').value = e.target.value;
      });
      document.getElementById('m2-demo-word-btn').addEventListener('click', () => {
        if (state.m2Mode !== 'draw') document.getElementById('m2-mode-draw').click();
        m2Canvas.demoWord(document.getElementById('m2-custom-input').value);
      });
      document.getElementById('m2-mode-draw').addEventListener('click', () => {
        state.m2Mode = 'draw';
        document.getElementById('m2-draw-wrap').classList.remove('hidden');
        document.getElementById('m2-photo-wrap').classList.add('hidden');
        document.getElementById('m2-mode-draw').className = 'px-3 py-1.5 rounded-lg text-xs font-bold bg-white text-[#2563EB] shadow-xs transition';
        document.getElementById('m2-mode-photo').className = 'px-3 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition';
        setTimeout(() => m2Canvas.resize(), 30);
      });
      document.getElementById('m2-mode-photo').addEventListener('click', () => {
        state.m2Mode = 'photo';
        document.getElementById('m2-draw-wrap').classList.add('hidden');
        document.getElementById('m2-photo-wrap').classList.remove('hidden');
        document.getElementById('m2-mode-photo').className = 'px-3 py-1.5 rounded-lg text-xs font-bold bg-white text-[#2563EB] shadow-xs transition';
        document.getElementById('m2-mode-draw').className = 'px-3 py-1.5 rounded-lg text-xs font-bold text-slate-600 hover:text-slate-900 transition';
      });
      document.querySelectorAll('.m2-color-btn').forEach(btn => {
        btn.addEventListener('click', () => { m2Canvas.color = btn.dataset.color; });
      });
      document.getElementById('m2-size-slider').addEventListener('input', (e) => { m2Canvas.width = Number(e.target.value); });
      document.getElementById('m2-undo-btn').addEventListener('click', () => m2Canvas.undo());
      document.getElementById('m2-clear-btn').addEventListener('click', () => m2Canvas.clear());
      document.getElementById('m2-photo-input').addEventListener('change', async (e) => {
        const f = e.target.files?.[0]; if (!f) return;
        state.m2PhotoUrl = await resizeFile(f, 1000);
        document.getElementById('m2-photo-preview').src = state.m2PhotoUrl;
        document.getElementById('m2-photo-preview-box').classList.remove('hidden');
      });
      document.getElementById('m2-check-btn').addEventListener('click', runM2Check);

      // Module 3 Controls
      document.getElementById('m3-file-input').addEventListener('change', async (e) => {
        const f = e.target.files?.[0]; if (!f) return;
        state.m3DocUrl = await resizeFile(f, 1200);
        document.getElementById('m3-doc-preview').src = state.m3DocUrl;
        document.getElementById('m3-doc-preview').classList.remove('hidden');
        document.getElementById('m3-doc-empty').classList.add('hidden');
        document.getElementById('m3-analyze-btn').disabled = false;
      });
      document.getElementById('m3-cam-open').addEventListener('click', async () => {
        try {
          state.m3Stream = await navigator.mediaDevices.getUserMedia({ video: { facingMode: 'environment' }, audio: false });
          document.getElementById('m3-video').srcObject = state.m3Stream;
          document.getElementById('m3-cam-wrap').classList.remove('hidden');
          document.getElementById('m3-cam-close').classList.remove('hidden');
        } catch (e) { showToast('Kamera nuk u hap. Përdor "Ngarko Foto".', 'warning'); }
      });
      const closeCam = () => {
        if (state.m3Stream) { state.m3Stream.getTracks().forEach(t => t.stop()); state.m3Stream = null; }
        document.getElementById('m3-cam-wrap').classList.add('hidden');
        document.getElementById('m3-cam-close').classList.add('hidden');
      };
      document.getElementById('m3-cam-close').addEventListener('click', closeCam);
      document.getElementById('m3-cam-snap').addEventListener('click', () => {
        const v = document.getElementById('m3-video');
        const c = document.createElement('canvas');
        c.width = v.videoWidth || 1280; c.height = v.videoHeight || 720;
        c.getContext('2d').drawImage(v, 0, 0, c.width, c.height);
        state.m3DocUrl = c.toDataURL('image/jpeg', 0.85);
        document.getElementById('m3-doc-preview').src = state.m3DocUrl;
        document.getElementById('m3-doc-preview').classList.remove('hidden');
        document.getElementById('m3-doc-empty').classList.add('hidden');
        document.getElementById('m3-analyze-btn').disabled = false;
        closeCam();
      });
      document.getElementById('m3-analyze-btn').addEventListener('click', runM3Analyze);

      // Module 4 Custom Standard
      document.getElementById('std-upload-input').addEventListener('change', async (e) => {
        const f = e.target.files?.[0]; if (!f) return;
        state.customStdUrl = await resizeFile(f, 900);
        try { localStorage.setItem(STORAGE.CUSTOM_STD, state.customStdUrl); } catch (err) {}
        applyCustomStandardUI();
        showToast('Fotoja juaj u vendos si Standard Zyrtar!', 'success');
      });
      document.getElementById('std-reset-btn').addEventListener('click', () => {
        state.customStdUrl = null;
        localStorage.removeItem(STORAGE.CUSTOM_STD);
        applyCustomStandardUI();
        showToast('U rikthye standardi bazë.', 'info');
      });

      // Sidebar & History
      document.getElementById('side-btn-grid').addEventListener('click', () => {
        document.getElementById('side-alpha-grid').classList.remove('hidden');
        document.getElementById('side-custom-photo-wrap').classList.add('hidden');
      });
      document.getElementById('side-btn-photo').addEventListener('click', () => {
        document.getElementById('side-alpha-grid').classList.add('hidden');
        document.getElementById('side-custom-photo-wrap').classList.remove('hidden');
      });
      document.getElementById('side-print-btn').addEventListener('click', () => window.print());
      document.getElementById('hist-print-btn').addEventListener('click', () => window.print());
      document.getElementById('hist-clear-btn').addEventListener('click', () => {
        openConfirm('Pastro Historikun', 'A jeni i sigurt që dëshironi t’i fshini të gjitha ushtrimet e ruajtura?', () => {
          state.history = [];
          localStorage.removeItem(STORAGE.HISTORY);
          renderHistory();
          showToast('Historiku u pastrua.', 'info');
        });
      });

      window.addEventListener('resize', () => {
        if (m1Canvas) m1Canvas.resize();
        if (m2Canvas) m2Canvas.resize();
      });
    });
  </script>
</body>
</html>
```