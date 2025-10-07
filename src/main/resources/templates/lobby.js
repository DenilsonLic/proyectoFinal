// ===== SELECCIÓN DE ELEMENTOS DEL DOM =====
const calendario = document.getElementById("calendar");
const mesAno = document.getElementById("month-year");
const btnMesAnterior = document.getElementById("prev-month");
const btnMesSiguiente = document.getElementById("next-month");

let fechaActual = new Date();

// ===== FUNCIÓN PARA DIBUJAR EL CALENDARIO =====
const dibujarCalendario = () => {
  const año = fechaActual.getFullYear();
  const mes = fechaActual.getMonth();

  const primerDiaMes = new Date(año, mes, 1);
  const ultimoDiaMes = new Date(año, mes + 1, 0);

  const ultimoDiaMesAnterior = new Date(año, mes, 0).getDate();
  const indicePrimerDia = primerDiaMes.getDay() === 0 ? 7 : primerDiaMes.getDay(); // Domingo como 7

  const meses = [
    "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
    "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
  ];

  // Actualiza encabezado con mes y año
  mesAno.textContent = `${meses[mes]} ${año}`;
  calendario.innerHTML = "";

  // ===== NOMBRES DE LOS DÍAS =====
  const nombresDias = ["Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"];
  nombresDias.forEach(nombre => {
    const celda = document.createElement("div");
    celda.classList.add("nombre-dia");
    celda.textContent = nombre;
    calendario.appendChild(celda);
  });

  // ===== DÍAS DEL MES ANTERIOR =====
  for (let x = indicePrimerDia - 2; x >= 0; x--) {
    const dia = document.createElement("div");
    dia.classList.add("dia", "otro-mes");
    dia.textContent = ultimoDiaMesAnterior - x;
    calendario.appendChild(dia);
  }

  // ===== DÍAS DEL MES ACTUAL =====
  for (let i = 1; i <= ultimoDiaMes.getDate(); i++) {
    const dia = document.createElement("div");
    dia.classList.add("dia");
    dia.textContent = i;

    const hoy = new Date();
    if (i === hoy.getDate() && mes === hoy.getMonth() && año === hoy.getFullYear()) {
      dia.classList.add("hoy");
    }

    dia.addEventListener("click", () => {
      alert(`📅 Día seleccionado: ${i} de ${meses[mes]} ${año}`);
    });

    calendario.appendChild(dia);
  }

  // ===== DÍAS DEL PRÓXIMO MES PARA COMPLETAR LA CUADRÍCULA =====
  const diasSiguientes = 42 - calendario.children.length;
  for (let j = 1; j <= diasSiguientes; j++) {
    const dia = document.createElement("div");
    dia.classList.add("dia", "otro-mes");
    dia.textContent = j;
    calendario.appendChild(dia);
  }
};

// ===== NAVEGACIÓN ENTRE MESES =====
btnMesAnterior.addEventListener("click", () => {
  fechaActual.setMonth(fechaActual.getMonth() - 1);
  dibujarCalendario();
});

btnMesSiguiente.addEventListener("click", () => {
  fechaActual.setMonth(fechaActual.getMonth() + 1);
  dibujarCalendario();
});

// ===== DIBUJA EL CALENDARIO AL CARGAR LA PÁGINA =====
dibujarCalendario();
