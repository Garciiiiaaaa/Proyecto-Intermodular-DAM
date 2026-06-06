/* ═══════════════════════════════════════════════════════════
   reservas.js — El Pájaro Verde
   Calendario visual de disponibilidad + lógica de precio
   ═══════════════════════════════════════════════════════════ */
document.addEventListener('DOMContentLoaded', function () {
    'use strict';

    // ── Datos del servidor ────────────────────────────────────
    // window.CAL_OCUPADAS, CAL_PRECIO_FDS, CAL_PRECIO_NORM, CAL_MIN_NOCHES
    // son inyectados por Thymeleaf en reservas.html mediante th:inline="javascript"
    var ocupadas    = window.CAL_OCUPADAS   || [];
    var precioFds   = window.CAL_PRECIO_FDS  || 220;
    var precioNorm  = window.CAL_PRECIO_NORM || 150;
    var minNoches   = window.CAL_MIN_NOCHES  || 2;

    // ── Referencias DOM ──────────────────────────────────────
    var calGrid           = document.getElementById('calGrid');
    var calTitle          = document.getElementById('calTitle');
    var calPrev           = document.getElementById('calPrev');
    var calNext           = document.getElementById('calNext');

    var inputInicio       = document.getElementById('fechaInicio');
    var inputFin          = document.getElementById('fechaFin');
    var displayInicio     = document.getElementById('displayFechaInicio');
    var displayFin        = document.getElementById('displayFechaFin');

    var priceBox          = document.getElementById('priceBox');
    var priceText         = document.getElementById('priceText');
    var warnBox           = document.getElementById('warnBox');
    var warnText          = document.getElementById('warnText');
    var inlineAlert       = document.getElementById('inlineAlert');
    var btnReservar       = document.getElementById('btnReservar');

    var reservaSidebar    = document.getElementById('reservaSidebar');
    var sidebarFechaIn    = document.getElementById('sidebarFechaInicio');
    var sidebarFechaFin   = document.getElementById('sidebarFechaFin');
    var sidebarNoches     = document.getElementById('sidebarNoches');
    var sidebarTotal      = document.getElementById('sidebarTotal');
    var sidebarTotalPrecio= document.getElementById('sidebarTotalPrecio');
    var sidebarWarn       = document.getElementById('sidebarWarn');

    // ── Estado del calendario ─────────────────────────────────
    var today   = new Date(); today.setHours(0, 0, 0, 0);
    var viewYear  = today.getFullYear();
    var viewMonth = today.getMonth();

    var selStart = null;   // Date seleccionada inicio
    var selEnd   = null;   // Date seleccionada fin

    // ── Utilidades de fecha ───────────────────────────────────
    function toLocalDate(d) {
        return new Date(d.getFullYear(), d.getMonth(), d.getDate());
    }

    function formatISO(d) {
        var mm = String(d.getMonth() + 1).padStart(2, '0');
        var dd = String(d.getDate()).padStart(2, '0');
        return d.getFullYear() + '-' + mm + '-' + dd;
    }

    function formatHuman(d) {
        var dias   = ['dom', 'lun', 'mar', 'mié', 'jue', 'vie', 'sáb'];
        var meses  = ['ene', 'feb', 'mar', 'abr', 'may', 'jun', 'jul', 'ago', 'sep', 'oct', 'nov', 'dic'];
        return dias[d.getDay()] + ' ' + d.getDate() + ' ' + meses[d.getMonth()] + ' ' + d.getFullYear();
    }

    // Construye el Set de strings "YYYY-MM-DD" de fechas bloqueadas
    function buildOcupadoSet() {
        var set = {};
        for (var i = 0; i < ocupadas.length; i++) {
            var rango = ocupadas[i];
            var cur = new Date(rango.inicio + 'T00:00:00');
            var fin = new Date(rango.fin + 'T00:00:00');
            while (cur <= fin) {
                set[formatISO(cur)] = true;
                cur.setDate(cur.getDate() + 1);
            }
        }
        return set;
    }

    var ocupadoSet = buildOcupadoSet();

    function isOcupada(d) {
        return ocupadoSet[formatISO(d)] === true;
    }

    // Devuelve true si ALGÚN día del rango está ocupado
    function rangeHasOcupada(start, end) {
        var cur = new Date(start);
        while (cur < end) {
            if (isOcupada(cur)) { return true; }
            cur.setDate(cur.getDate() + 1);
        }
        return false;
    }

    // ── Precio ────────────────────────────────────────────────
    function esFds(d) {
        var dow = d.getDay(); // 0=dom,6=sáb,5=vie
        return dow === 5 || dow === 6;
    }

    function calcularPrecioTotal(start, end) {
        var total = 0;
        var cur = new Date(start);
        while (cur < end) {
            total += esFds(cur) ? precioFds : precioNorm;
            cur.setDate(cur.getDate() + 1);
        }
        return total;
    }

    function numNoches(start, end) {
        return Math.round((end - start) / 86400000);
    }

    // ── Alert inline ──────────────────────────────────────────
    function showAlert(msg, type) {
        // type: 'error' | 'warn'
        inlineAlert.textContent = msg;
        inlineAlert.style.display = 'flex';
        if (type === 'error') {
            inlineAlert.style.background = '#fee2e2';
            inlineAlert.style.border = '1px solid #fca5a5';
            inlineAlert.style.color = '#991b1b';
        } else {
            inlineAlert.style.background = '#fef3c7';
            inlineAlert.style.border = '1px solid #fcd34d';
            inlineAlert.style.color = '#92400e';
        }
        setTimeout(function () { inlineAlert.style.display = 'none'; }, 4000);
    }

    // ── Actualizar UI tras selección ─────────────────────────
    function updateUI() {
        if (!selStart) {
            displayInicio.textContent = 'Seleccionar en el calendario';
            displayInicio.style.color = 'var(--color-text-muted)';
            displayFin.textContent = 'Seleccionar en el calendario';
            displayFin.style.color = 'var(--color-text-muted)';
            priceBox.style.display = 'none';
            warnBox.style.display  = 'none';
            reservaSidebar.style.display = 'none';
            inputInicio.value = '';
            inputFin.value = '';
            return;
        }

        // Display de inicio
        displayInicio.textContent = formatHuman(selStart);
        displayInicio.style.color = 'var(--color-text)';
        inputInicio.value = formatISO(selStart);

        if (!selEnd) {
            displayFin.textContent = 'Elige la salida';
            displayFin.style.color = 'var(--color-text-muted)';
            priceBox.style.display = 'none';
            warnBox.style.display  = 'none';
            reservaSidebar.style.display = 'none';
            inputFin.value = '';
            return;
        }

        // Display de fin
        displayFin.textContent = formatHuman(selEnd);
        displayFin.style.color = 'var(--color-text)';
        inputFin.value = formatISO(selEnd);

        var noches = numNoches(selStart, selEnd);

        // ── Sidebar ───────────────────────────────────────────
        reservaSidebar.style.display = 'block';
        sidebarFechaIn.textContent  = formatHuman(selStart);
        sidebarFechaFin.textContent = formatHuman(selEnd);
        sidebarNoches.textContent   = noches + (noches === 1 ? ' noche' : ' noches');

        if (noches >= minNoches) {
            var precio = calcularPrecioTotal(selStart, selEnd);
            sidebarTotal.style.display = 'flex';
            sidebarTotalPrecio.textContent = precio.toFixed(0) + ' €';
            sidebarWarn.style.display = 'none';

            priceText.textContent = noches + ' noches · Total estimado: ' + precio.toFixed(0) + ' €';
            priceBox.style.display = 'block';
            warnBox.style.display  = 'none';
        } else {
            sidebarTotal.style.display = 'none';
            var msgMin = 'Mínimo ' + minNoches + ' noches. Has seleccionado ' + noches + '.';
            sidebarWarn.style.display = 'block';
            sidebarWarn.textContent = msgMin;

            warnText.textContent = msgMin;
            warnBox.style.display = 'block';
            priceBox.style.display = 'none';
        }
    }

    // ── Renderizar mes ────────────────────────────────────────
    function renderMonth(year, month) {
        var MESES = ['Enero','Febrero','Marzo','Abril','Mayo','Junio','Julio','Agosto','Septiembre','Octubre','Noviembre','Diciembre'];
        calTitle.textContent = MESES[month] + ' ' + year;

        var firstDay = new Date(year, month, 1);
        var lastDay  = new Date(year, month + 1, 0);

        // Lunes = 0
        var startDow = (firstDay.getDay() + 6) % 7;

        var html = '';

        // Celdas vacías iniciales
        for (var e = 0; e < startDow; e++) {
            html += '<div class="cal-cell empty"></div>';
        }

        for (var d = 1; d <= lastDay.getDate(); d++) {
            var dt = new Date(year, month, d);
            var iso = formatISO(dt);
            var cls = 'cal-cell';

            var isPast     = dt < today;
            var isOcup     = isOcupada(dt);
            var isToday    = formatISO(dt) === formatISO(today);
            var isSelStart = selStart && formatISO(dt) === formatISO(selStart);
            var isSelEnd   = selEnd   && formatISO(dt) === formatISO(selEnd);
            var isInRange  = selStart && selEnd && dt > selStart && dt < selEnd;

            if (isPast)     { cls += ' past'; }
            else if (isOcup){ cls += ' occupied'; }
            else {
                if (isSelStart){ cls += ' sel-start'; }
                if (isSelEnd)  { cls += ' sel-end';   }
                if (isInRange) { cls += ' in-range';  }
            }

            if (isToday)    { cls += ' today'; }

            html += '<div class="' + cls + '" data-date="' + iso + '">' + d + '</div>';
        }

        calGrid.innerHTML = html;

        // Eventos de clic
        var cells = calGrid.querySelectorAll('.cal-cell:not(.past):not(.occupied):not(.empty)');
        for (var i = 0; i < cells.length; i++) {
            cells[i].addEventListener('click', onCellClick);
        }
    }

    function onCellClick(e) {
        var iso = e.currentTarget.getAttribute('data-date');
        var clicked = new Date(iso + 'T00:00:00');

        if (!selStart || (selStart && selEnd)) {
            // Primer clic: nueva selección
            selStart = clicked;
            selEnd   = null;
        } else {
            // Segundo clic
            if (clicked <= selStart) {
                // Clic anterior al inicio: reiniciar
                selStart = clicked;
                selEnd   = null;
            } else {
                // Verificar que el rango no cruce fechas ocupadas
                if (rangeHasOcupada(selStart, clicked)) {
                    showAlert('Las fechas seleccionadas incluyen días no disponibles. Por favor elige otro rango.', 'error');
                    selStart = null;
                    selEnd   = null;
                } else {
                    selEnd = clicked;
                }
            }
        }

        updateUI();
        renderMonth(viewYear, viewMonth);
    }

    // ── Navegación de meses ───────────────────────────────────
    calPrev.addEventListener('click', function () {
        viewMonth--;
        if (viewMonth < 0) { viewMonth = 11; viewYear--; }
        renderMonth(viewYear, viewMonth);
    });

    calNext.addEventListener('click', function () {
        viewMonth++;
        if (viewMonth > 11) { viewMonth = 0; viewYear++; }
        renderMonth(viewYear, viewMonth);
    });

    // ── Submit con validación ─────────────────────────────────
    document.getElementById('reservaForm').addEventListener('submit', function (e) {
        if (!selStart || !selEnd) {
            e.preventDefault();
            showAlert('Por favor, selecciona las fechas de entrada y salida.', 'error');
            return;
        }

        var noches = numNoches(selStart, selEnd);
        if (noches < minNoches) {
            e.preventDefault();
            showAlert('El mínimo de noches es ' + minNoches + '. Has seleccionado ' + noches + '.', 'warn');
            return;
        }

        // Loading state
        btnReservar.textContent = 'Procesando…';
        btnReservar.disabled = true;
    });

    // ── Init ──────────────────────────────────────────────────
    // Restaurar selección si los inputs ya tienen valor (p.ej. error de validación)
    if (inputInicio.value) {
        selStart = new Date(inputInicio.value + 'T00:00:00');
    }
    if (inputFin.value) {
        selEnd = new Date(inputFin.value + 'T00:00:00');
    }

    updateUI();
    renderMonth(viewYear, viewMonth);
});