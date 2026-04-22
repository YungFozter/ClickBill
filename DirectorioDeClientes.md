<!DOCTYPE html>

<html class="dark" lang="es"><head>
<meta charset="utf-8"/>
<meta content="width=device-width, initial-scale=1.0" name="viewport"/>
<script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
<link href="https://fonts.googleapis.com/css2?family=Space+Grotesk:wght@300;400;500;600;700&amp;family=Manrope:wght@300;400;500;600;700&amp;display=swap" rel="stylesheet"/>
<link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=swap" rel="stylesheet"/>
<link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=swap" rel="stylesheet"/>
<script id="tailwind-config">
      tailwind.config = {
        darkMode: "class",
        theme: {
          extend: {
            colors: {
              "on-surface-variant": "#434652",
              "tertiary-container": "#853100",
              "on-surface": "#1a1c1c",
              "surface-variant": "#e2e2e2",
              "surface-container": "#eeeeee",
              "primary-fixed": "#d9e2ff",
              "on-primary-fixed": "#001945",
              "surface-container-lowest": "#ffffff",
              "tertiary-fixed": "#ffdbcd",
              "surface-dim": "#dadada",
              "on-tertiary-fixed": "#360f00",
              "surface-tint": "#2b5bb5",
              "surface-container-low": "#f3f3f3",
              "outline-variant": "#c3c6d4",
              "on-secondary-fixed": "#001f23",
              "inverse-surface": "#2f3131",
              "on-tertiary": "#ffffff",
              "on-secondary-container": "#006974",
              "primary": "#003178",
              "surface-container-highest": "#e2e2e2",
              "on-secondary-fixed-variant": "#004f57",
              "on-tertiary-fixed-variant": "#7d2d00",
              "surface-bright": "#f9f9f9",
              "on-background": "#1a1c1c",
              "secondary-fixed-dim": "#56d7e9",
              "tertiary-fixed-dim": "#ffb596",
              "secondary-fixed": "#93f1ff",
              "secondary": "#006973",
              "on-error": "#ffffff",
              "on-tertiary-container": "#ffa781",
              "on-secondary": "#ffffff",
              "on-primary-fixed-variant": "#00429c",
              "on-primary": "#ffffff",
              "error-container": "#ffdad6",
              "tertiary": "#602100",
              "secondary-container": "#6debfd",
              "primary-container": "#0d47a1",
              "on-primary-container": "#a1bbff",
              "error": "#ba1a1a",
              "primary-fixed-dim": "#b0c6ff",
              "inverse-primary": "#b0c6ff",
              "surface": "#f9f9f9",
              "on-error-container": "#93000a",
              "inverse-on-surface": "#f1f1f1",
              "background": "#f9f9f9",
              "outline": "#737783",
              "surface-container-high": "#e8e8e8"
            },
            fontFamily: {
              "headline": ["Space Grotesk"],
              "body": ["Manrope"],
              "label": ["Manrope"]
            },
            borderRadius: {"DEFAULT": "0.125rem", "lg": "0.25rem", "xl": "0.5rem", "full": "0.75rem"},
          },
        },
      }
    </script>
<style>
        body {
            background-color: #0B0E14;
            background-image: radial-gradient(circle at 50% -20%, #0d47a133 0%, transparent 50%);
            color: #ffffff;
        }
        .glass-card {
            background: rgba(255, 255, 255, 0.05);
            backdrop-filter: blur(12px);
            border: 1px solid rgba(109, 235, 253, 0.1);
        }
        .aurora-border {
            border: 0.5px solid rgba(34, 211, 238, 0.3);
        }
        .neon-glow {
            box-shadow: 0 0 15px rgba(34, 211, 238, 0.4);
        }
        input::placeholder, textarea::placeholder {
            color: rgba(255, 255, 255, 0.4);
        }
    </style>
<style>
    body {
      min-height: max(884px, 100dvh);
    }
  </style>
  </head>
<body class="font-body min-h-screen pb-32">
<!-- Top App Bar -->
<header class="fixed top-0 w-full z-50 bg-[#0B0E14]/80 backdrop-blur-xl dark:bg-[#0B0E14]/80 border-b border-white/10 shadow-[0_8px_32px_0_rgba(0,0,0,0.3)]">
<div class="flex items-center px-6 h-16 w-full max-w-none">
<button class="text-cyan-400 dark:text-cyan-300 active:scale-95 duration-200 p-2 hover:bg-white/5 rounded-full transition-colors">
<span class="material-symbols-outlined">arrow_back</span>
</button>
<h1 class="ml-4 font-['Space_Grotesk'] font-bold tracking-tight text-white text-lg">REGISTRAR PRODUCTO</h1>
</div>
</header>
<main class="pt-24 px-6 max-w-2xl mx-auto space-y-8">
<!-- Section 1: Image & SKU -->
<section class="grid grid-cols-1 md:grid-cols-3 gap-6 items-start">
<div class="md:col-span-1 flex flex-col items-center">
<div class="glass-card aurora-border w-full aspect-square rounded-[2rem] flex flex-col items-center justify-center cursor-pointer hover:bg-white/10 transition-all group overflow-hidden relative">
<div class="absolute inset-0 bg-gradient-to-tr from-cyan-500/10 to-transparent opacity-0 group-hover:opacity-100 transition-opacity"></div>
<span class="material-symbols-outlined text-4xl text-cyan-400 mb-2">photo_camera</span>
<span class="text-[10px] font-headline tracking-widest text-cyan-200/60 uppercase">Subir Imagen</span>
<div class="absolute inset-0 border-[0.5px] border-cyan-400/20 rounded-[2rem]"></div>
</div>
</div>
<div class="md:col-span-2 space-y-4">
<label class="block text-[10px] font-headline tracking-[0.2em] text-cyan-400/80 uppercase ml-2">SKU / Código de Barras</label>
<div class="relative group">
<input class="w-full bg-white/5 aurora-border rounded-2xl py-4 px-5 text-white focus:outline-none focus:ring-1 focus:ring-cyan-400/50 transition-all font-headline" placeholder="Escanea o ingresa código" type="text"/>
<button class="absolute right-4 top-1/2 -translate-y-1/2 text-cyan-400 active:scale-90 transition-transform">
<span class="material-symbols-outlined">barcode_scanner</span>
</button>
</div>
</div>
</section>
<!-- Section 2: Product Name -->
<section class="space-y-3">
<label class="block text-[10px] font-headline tracking-[0.2em] text-cyan-400/80 uppercase ml-2">Nombre del Producto</label>
<input class="w-full bg-white/10 aurora-border rounded-[24px] py-5 px-6 text-xl font-headline font-medium text-white focus:outline-none focus:bg-white/[0.15] transition-all" placeholder="Ej: Laptop Pro Aurora" type="text"/>
</section>
<!-- Section 3: Pricing & Inventory -->
<section class="space-y-4">
<div class="space-y-3">
<label class="block text-[10px] font-headline tracking-[0.2em] text-cyan-400/80 uppercase ml-2">Precio de venta</label>
<div class="relative">
<span class="absolute left-6 top-1/2 -translate-y-1/2 text-cyan-400 font-headline text-lg">$</span>
<input class="w-full bg-white/5 aurora-border rounded-2xl py-5 pl-12 pr-6 text-2xl font-headline font-bold text-white focus:outline-none focus:ring-1 focus:ring-cyan-400/50" placeholder="0.00" type="number"/>
</div>
</div>
<!-- Collapsible Inventory -->
<div class="glass-card rounded-[2rem] overflow-hidden">
<button class="w-full px-6 py-5 flex items-center justify-between hover:bg-white/5 transition-colors">
<div class="flex items-center gap-3">
<span class="material-symbols-outlined text-cyan-400">inventory_2</span>
<span class="font-headline text-sm tracking-wide text-white/90">Gestión de Inventario (Opcional)</span>
</div>
<span class="material-symbols-outlined text-cyan-400">expand_more</span>
</button>
<div class="p-6 pt-2 grid grid-cols-1 md:grid-cols-3 gap-4">
<div class="space-y-2">
<label class="text-[10px] font-headline text-slate-400 uppercase tracking-widest ml-1">Costo</label>
<input class="w-full bg-white/5 border border-white/10 rounded-xl p-3 text-white text-sm focus:outline-none focus:border-cyan-400/30" placeholder="0.00" type="number"/>
</div>
<div class="space-y-2">
<label class="text-[10px] font-headline text-slate-400 uppercase tracking-widest ml-1">Stock Actual</label>
<input class="w-full bg-white/5 border border-white/10 rounded-xl p-3 text-white text-sm focus:outline-none focus:border-cyan-400/30" placeholder="0" type="number"/>
</div>
<div class="space-y-2">
<label class="text-[10px] font-headline text-slate-400 uppercase tracking-widest ml-1">Stock Mínimo</label>
<input class="w-full bg-white/5 border border-white/10 rounded-xl p-3 text-white text-sm focus:outline-none focus:border-cyan-400/30" placeholder="0" type="number"/>
</div>
</div>
</div>
</section>
<!-- Section 4: Classification -->
<section class="grid grid-cols-1 md:grid-cols-2 gap-6">
<div class="space-y-3">
<label class="block text-[10px] font-headline tracking-[0.2em] text-cyan-400/80 uppercase ml-2">Categoría</label>
<div class="relative">
<select class="w-full appearance-none bg-white/5 aurora-border rounded-2xl py-4 px-5 text-white/80 focus:outline-none focus:ring-1 focus:ring-cyan-400/50 font-body text-sm cursor-pointer">
<option class="bg-[#0B0E14]" value="">Seleccionar categoría</option>
<option class="bg-[#0B0E14]" value="electronics">Electrónica</option>
<option class="bg-[#0B0E14]" value="software">Software</option>
<option class="bg-[#0B0E14]" value="services">Servicios</option>
</select>
<span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-cyan-400 pointer-events-none">unfold_more</span>
</div>
</div>
<div class="space-y-3">
<label class="block text-[10px] font-headline tracking-[0.2em] text-cyan-400/80 uppercase ml-2">Unidad de medida</label>
<div class="relative">
<select class="w-full appearance-none bg-white/5 aurora-border rounded-2xl py-4 px-5 text-white/80 focus:outline-none focus:ring-1 focus:ring-cyan-400/50 font-body text-sm cursor-pointer">
<option class="bg-[#0B0E14]" value="unit">Unidad (und)</option>
<option class="bg-[#0B0E14]" value="service">Servicio (srv)</option>
<option class="bg-[#0B0E14]" value="box">Caja (cj)</option>
</select>
<span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-cyan-400 pointer-events-none">unfold_more</span>
</div>
</div>
</section>
<!-- Section 5: Documentos -->
<section class="space-y-3">
<label class="block text-[10px] font-headline tracking-[0.2em] text-cyan-400/80 uppercase ml-2">Descripción larga (Opcional)</label>
<textarea class="w-full bg-white/5 aurora-border rounded-2xl py-4 px-5 text-white focus:outline-none focus:ring-1 focus:ring-cyan-400/50 transition-all font-body text-sm resize-none" placeholder="Detalles técnicos, características y notas adicionales..." rows="4"></textarea>
</section>
<!-- Primary Action Button -->
<div class="pt-6">
<button class="w-full bg-gradient-to-r from-cyan-500 to-blue-600 py-5 rounded-2xl text-white font-headline font-bold tracking-widest text-sm uppercase neon-glow hover:scale-[1.02] active:scale-95 transition-all flex items-center justify-center gap-3">
<span class="material-symbols-outlined">save</span>
                Guardar Producto
            </button>
</div>
</main>
<!-- BottomNavBar -->
<nav class="fixed bottom-0 left-0 w-full z-50 flex justify-around items-center px-4 pb-6 pt-3 bg-slate-50/80 dark:bg-blue-950/20 backdrop-blur-2xl rounded-t-3xl shadow-[0_-4px_20px_rgba(0,49,120,0.04)]">
<a class="flex flex-col items-center justify-center bg-cyan-400/20 text-blue-900 dark:text-cyan-200 rounded-xl px-3 py-1 transition-transform active:scale-90" href="#">
<span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 1;">home</span>
<span class="font-['Manrope'] text-[10px] font-semibold tracking-wide">Home</span>
</a>
<a class="flex flex-col items-center justify-center text-slate-500 dark:text-blue-200/50 hover:bg-white/50 dark:hover:bg-blue-800/30 transition-transform active:scale-90" href="#">
<span class="material-symbols-outlined">group</span>
<span class="font-['Manrope'] text-[10px] font-semibold tracking-wide">Clients</span>
</a>
<a class="flex flex-col items-center justify-center text-slate-500 dark:text-blue-200/50 hover:bg-white/50 dark:hover:bg-blue-800/30 transition-transform active:scale-90" href="#">
<span class="material-symbols-outlined">inventory_2</span>
<span class="font-['Manrope'] text-[10px] font-semibold tracking-wide">Products</span>
</a>
<a class="flex flex-col items-center justify-center text-slate-500 dark:text-blue-200/50 hover:bg-white/50 dark:hover:bg-blue-800/30 transition-transform active:scale-90" href="#">
<span class="material-symbols-outlined">history</span>
<span class="font-['Manrope'] text-[10px] font-semibold tracking-wide">History</span>
</a>
<a class="flex flex-col items-center justify-center text-slate-500 dark:text-blue-200/50 hover:bg-white/50 dark:hover:bg-blue-800/30 transition-transform active:scale-90" href="#">
<span class="material-symbols-outlined">settings</span>
<span class="font-['Manrope'] text-[10px] font-semibold tracking-wide">Settings</span>
</a>
</nav>
<!-- Background Decoration -->
<div class="fixed top-1/4 -right-24 w-64 h-64 bg-cyan-600/10 rounded-full blur-[120px] -z-10 pointer-events-none"></div>
<div class="fixed bottom-1/4 -left-24 w-64 h-64 bg-blue-600/10 rounded-full blur-[120px] -z-10 pointer-events-none"></div>
</body></html>