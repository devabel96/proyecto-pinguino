document.addEventListener("DOMContentLoaded", async function() {

    // proteger la ruta
    if(!obtenerToken()) {
        window.location.replace("login.html");
    }

    // variables con las que vamos a trabajar
    const hoy = new Date();
    const mes = hoy.getMonth() + 1;
    const anio = hoy.getFullYear();


    // listamos las categorias
    let listaCategorias = await getCategorias();

    // gastos por mes
    let listaGastos = await getGastos();

    // cargar las categorías en el <select>
    const selectCategorias = document.getElementById("categoriasSel");

    listaCategorias.forEach(categoria => {
        const option = document.createElement("option");
        option.value = categoria.idCategoria;
        option.textContent = categoria.nombre;
        selectCategorias.appendChild(option);

    });

    // accion de registrar gasto
    document.getElementById("btRegistrar").addEventListener("click", registrarGasto);

    async function registrarGasto() {
        let descripcion =  document.getElementById("descripcion").value;
        let monto = parseFloat(document.getElementById("montoId").value);

        if (monto < 0) {
            alert("⚠️ El monto no puede ser negativo");
            return;
        }

        if (isNaN(monto)) {
            alert("⚠️ Introduce un número válido");
            return;
        }


        let fechaInput = document.getElementById("fecha").value;
        let horaActual = new Date().toTimeString().slice(0, 8);
        let fecha = fechaInput + "T" + horaActual; 

        let categoria = document.getElementById("categoriasSel").value;

        
        let categoriaNum = parseInt(categoria);

        // validamos que los campos no esten vacíos
        if (!descripcion.trim() || !fechaInput || !categoria) {
            alert("⚠️ Rellena todos los campos");
            return
        }

       // const respuestaCrearGasto = document.getElementById("respuestaCrearGasto");

       try {
            const nuevoGasto = await crearGasto(descripcion, monto, fecha, {idCategoria: categoriaNum })

            document.getElementById("descripcion").value = "";
            document.getElementById("montoId").value = "";
            document.getElementById("fecha").value = "";
            document.getElementById("categoriasSel").value = "";

            alert("✅Gasto registrado con exito.");

       } catch(e) {
            alert("⚠️No se puede registrar, (error de formato).");
       }
    }

    // cargar la lista de gastos.
    const contenedorLista = document.getElementById("listaGastos");

    document.getElementById("btBuscarGasto").addEventListener("click", mostrarListaGastos);

    async function mostrarListaGastos() {
        document.getElementById("totalMes").textContent = "";
        let textoGasto = document.getElementById("textoGasto").value;

        if (!textoGasto) {
            alert("Ingresa una palabra clave.");
            return;
        }

        const resultado = await buscadorTexto(textoGasto);

        if (!resultado || resultado.length === 0 ) {
            alert("⚠️ No se encontraron gastos con ese criterio.");
            return;
        }

        document.getElementById("textoGasto").value = "";
        
        pintarGastos(resultado);
    }

    // seleccionamos el boton
    const btFiltroMes = document.getElementById("btFiltroMes");
    btFiltroMes.addEventListener("click", filtroMesAnio);

    async function filtroMesAnio() {

        const gastosLista = document.getElementById("listaGastos");
        const fechaInput = document.getElementById("filtroMes").value;

        if (!fechaInput) {
            alert("Selecciona un mes.")
        }

        const partesFecha = fechaInput.split("-");

        const parteMes = parseInt(partesFecha[1]);
        const parteAnio = parseInt(partesFecha[0]);
        
        let totalMes =  document.getElementById("totalMes");
        const nombreMes = new Date(fechaInput).toLocaleString("es-ES", { month: "long"});
        const resumenMes = await getResumen(parteMes, parteAnio);
        document.getElementById("totalMes").textContent = "Total gastado en: " +  nombreMes + ": " + resumenMes.totalMes + " €";

        const gastosFiltrados = await getGastosPorMes(parteMes, parteAnio)

        if (gastosFiltrados.length === 0) {
            alert("Sin gastos este mes");
            contenedorLista.innerHTML = "";
            return;
        }

        pintarGastos(gastosFiltrados);
        
    }


    // función para pintar los gastos
    async function pintarGastos(gastos) {
        
        document.getElementById("respuestaCrearGasto").textContent = "";
        const contenedorLista = document.getElementById("contenedorLista");
        const contenedorUl = document.getElementById("listaGastos");


        if (gastos.length === 0) {
                contenedorLista.style.display = "none";
                return;
            } else {
                contenedorLista.style.display = "";
            }

        contenedorUl.innerHTML = "";

        gastos.forEach(gasto => {
            const lista = document.createElement("li");
            lista.classList.add("expense-list__item");

            const botonEliminar = document.createElement("button");
            botonEliminar.textContent = "Eliminar";
            botonEliminar.classList.add("btn", "btn--peligro", "btn--lista");

            const botonEditar = document.createElement("button");
            botonEditar.textContent = "Editar";
            botonEditar.classList.add("btn", "btn--editar", "btn--lista");

            lista.textContent = gasto.descripcion + " | " + gasto.monto + " € | " + new Date(gasto.fecha).toLocaleString("es-ES");

            lista.appendChild(botonEliminar);
            lista.appendChild(botonEditar);
            contenedorUl.appendChild(lista);


            // para eliminar el gasto
            botonEliminar.addEventListener("click", () => {

                const confirmacion = confirm("¿Seguro que quieres eliminar este gasto?");

                if (!confirmacion) {
                    return;
                }

                try {
                    eliminarGasto(gasto.idGasto);
                    lista.remove();

                    if (contenedorUl.children.length === 0) {
                    contenedorLista.style.display = "none";
                    }

                    document.getElementById("respuestaCrearGasto").textContent = "Gasto eliminado exitosamente"; 

                    setTimeout(() => {
                    document.getElementById("respuestaCrearGasto").textContent = "";
                    }, 3000); 

                } catch(e) {
                    alert("No se pudo eliminar");
                    console.error(e);
                }
                
             })
            // para editar el gasto
            botonEditar.addEventListener("click", () => {

                const btRegistrarActualizar = document.getElementById("btRegistrar");

                // clonamos el botón para eliminar los listeners anteriores
                const btRegActClonado = btRegistrarActualizar.cloneNode(true);
                btRegistrarActualizar.parentNode.replaceChild(btRegActClonado, btRegistrarActualizar);

                btRegActClonado.textContent = "Actualizar";

                document.getElementById("descripcion").value = gasto.descripcion;
                document.getElementById("montoId").value = gasto.monto;
                document.getElementById("fecha").value = gasto.fecha.slice(0, 10);
                document.getElementById("categoriasSel").value = gasto.idCategoria;


                 btRegActClonado.addEventListener("click", async () => {
                    let descripcionEdit = document.getElementById("descripcion").value;
                    let montoInput = document.getElementById("montoId").value;

                    let fechaInput = document.getElementById("fecha").value;
                    let horaActual = new Date().toTimeString().slice(0, 8);
                    let fechaEdit = fechaInput + "T" + horaActual;

                    let categoriaInput = document.getElementById("categoriasSel").value;

                    let montoEdit = parseFloat(montoInput);
                    let categoriaEdit = parseInt(categoriaInput);

                    try {
                        await editarGasto(gasto.idGasto, descripcionEdit, montoEdit, fechaEdit, { idCategoria : categoriaEdit });

                    // vuelvo el nombre del boton
                    btRegActClonado.textContent = "Registrar Gasto";
                    // limpio los inputs
                    document.getElementById("descripcion").value = "";
                    document.getElementById("montoId").value = "";
                    document.getElementById("fecha").value = "";
                    document.getElementById("categoriasSel").value = "";

                    alert("✅¡Edición exitosa!")
                    } catch(e) {
                        alert("⚠️No se puedo editar.")
                    }

                    
                });
                
            });
        });
    }

    const btCrearCategoria = document.getElementById("btNuevaCategoria");
    btCrearCategoria.addEventListener("click", () => {
        document.getElementById("formularioCategoria").style.display = "block";
    });

    const btCrearCat = document.getElementById("crearCat");
    btCrearCat.addEventListener("click", async () => {

        const nombreCategoria = document.getElementById("nombreCat").value;

        if(!nombreCategoria) {
            alert("Dale nombre a la nueva categoría");
            return;
        }

        try {

        const nuevaCategoria = await crearCategoria(nombreCategoria);
        const option = document.createElement("option");
        option.value = nuevaCategoria.idCategoria;
        option.textContent = nombreCategoria;
        selectCategorias.append(option);

        document.getElementById("formularioCategoria").style.display = "none";

        alert("✅Categoría registrada con exito");

        document.getElementById("nombreCat").value = "";

        } catch(e) {
            alert("⚠️Error")
        }
        
    });

    document.getElementById("btLogOut").addEventListener("click", logout);
});