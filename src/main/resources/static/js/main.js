/* ═══════════════════════════════════════════════════════════
   main.js — El Pájaro Verde
   Toggle menú móvil + enlace activo en la navegación
   ═══════════════════════════════════════════════════════════ */
document.addEventListener('DOMContentLoaded', function () {
    'use strict';

    // ── Menú móvil ───────────────────────────────────────────
    var toggle   = document.getElementById('mobile-toggle');
    var mobileMenu = document.getElementById('mobile-menu');

    if (toggle && mobileMenu) {
        toggle.addEventListener('click', function () {
            mobileMenu.classList.toggle('open');
        });

        // Cerrar el menú al hacer clic en cualquier enlace del mobile-menu
        var mobileLinks = mobileMenu.getElementsByTagName('a');
        for (var i = 0; i < mobileLinks.length; i++) {
            mobileLinks[i].addEventListener('click', function () {
                mobileMenu.classList.remove('open');
            });
        }
    }

    // ── Marcar enlace activo en la navegación ────────────────
    var pathname = window.location.pathname;

    // Seleccionar todos los nav-links del desktop y del móvil
    var allNavLinks = document.querySelectorAll('.main-nav .nav-link, .mobile-menu a');
    for (var j = 0; j < allNavLinks.length; j++) {
        var link = allNavLinks[j];
        var href = link.getAttribute('href');
        if (href && href === pathname) {
            link.classList.add('active');
        }
    }
});
