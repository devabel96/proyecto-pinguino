document.addEventListener("DOMContentLoaded", async function() {

    if (!obtenerToken()) {
        window.location.replace("login.html");
    }

    const hoy = new Date();
    const mes = hoy.getMonth() + 1;
    const anio = hoy.getFullYear();

    const perfil = await getPerfil();
    const nombrePerfil = perfil.nombre;

    let resumen = await getResumen(mes, anio); // total mes

    let listaCategorias = await getCategorias();

    let ultimosGastos = await getGastos();

    // manipulación del dashboard.html con los id

    // Mostramos el nombre del usuario en la cabecera
    let nombreUser =  document.getElementById("nombreUser");
    nombreUser.textContent = nombrePerfil;
    
    // Total gasto en el mes
    let totalMes = document.getElementById("totalMes");
    totalMes.textContent = resumen.totalMes.toFixed(2) + " €";

    // creación de botones de categoría
    const contenedorCat = document.getElementById("categoriaBts"); // seleccionamos el div

    listaCategorias.forEach(categoria => {
        const boton = document.createElement("button");
        boton.textContent = categoria.nombre;
        boton.classList.add("btn", "btn--exito");
        contenedorCat.appendChild(boton);

        boton.addEventListener("click", async () => {
            const stats = await getEstadisticas(mes, anio);
            console.log(stats);
            console.log(categoria.nombre);
            const categoriaStats = stats.find(s => s.nombreCategoria === categoria.nombre);

            if (!categoriaStats) {
                document.getElementById("nombreCategoria").textContent = "en " + categoria.nombre + " es";
                totalMes.textContent = ": 0 €";
                return;
            } else {
                document.getElementById("nombreCategoria").textContent = "en " + categoria.nombre + " es: ";
                totalMes.textContent = categoriaStats.total.toFixed(2) + " €";   
            }
        })
    });


    // mostramos los gastos por cada categoría


    // Mostramos los ultimos gastos
    const ultGastos = document.getElementById("ultimosGastos");

    ultimosGastos
        .sort((a, b) => new Date(b.fecha) - new Date(a.fecha))
        .slice(0, 5)
        .forEach(gasto => {
        const lista = document.createElement("li");
        lista.classList.add("expense-list__item");

        if (ultimosGastos.length > 0) {
            document.getElementById("contenedorLista").style.display = "";
        }

        lista.textContent = gasto.descripcion + " | " + gasto.monto + " € | " +
        new Date(gasto.fecha).toLocaleString("es-ES");

        ultGastos.appendChild(lista);
    })

    document.getElementById("btFiltro").addEventListener("click", filtroMesAnio);

    // filtro por mes y año
    async function filtroMesAnio() {

        const ultGastos = document.getElementById("ultimosGastos");
        const fecha = document.getElementById("filtro").value;

        if (!fecha) {
            alert("Selecciona una fecha.")
        }

        const nombreMes = new Date(fecha).toLocaleString("es-ES", { month: "long" });
        document.getElementById("nombreCategoria").textContent = "en " + nombreMes + ": ";

        const partesFecha = fecha.split("-");
        
        const anioFiltro = parseInt(partesFecha[0]);
        const mesFiltro = parseInt(partesFecha[1]);

        const nuevoResumen = await getResumen(mesFiltro, anioFiltro);
        document.getElementById("totalMes").textContent = nuevoResumen.totalMes + " €";

        ultGastos.innerHTML = "";

        const gastosFiltrados = await getGastosPorMes(mesFiltro, anioFiltro);

        let contenedorGastosFiltrados = document.getElementById("contenedorLista");

            if (gastosFiltrados.length === 0) {
                contenedorGastosFiltrados.style.display = "none";
                return;
            } else {
                contenedorGastosFiltrados.style.display = "";
            }

        gastosFiltrados.forEach(gasto => {


            const lista = document.createElement("li");
            lista.classList.add("expense-list__item");

            lista.textContent = gasto.descripcion + " | " + gasto.monto + " € | " + new Date(gasto.fecha).toLocaleString("es-ES");

            ultGastos.appendChild(lista);
        })
    }


    // cerrar sesión
    document.getElementById("btLogOut").addEventListener("click", logout);
});