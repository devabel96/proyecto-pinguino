const apiUrl = "http://localhost:8080/";


const obtenerToken = () => {
    return localStorage.getItem('token');
}


const request = async (ruta, method, body) => {
    const token = localStorage.getItem('token');
    const url = `${apiUrl}${ruta}`;

    const options = {
    method,
    headers: {
        "Authorization": "Bearer " +  obtenerToken(),
        "Content-Type": "application/json"
        },
    body: body ? JSON.stringify(body) : null
        
    };
    
    const response = await fetch(url, options);

    if (response.ok) {
        if (response.status === 204) {
            return null;
        }
        return response.json();
    } else {
        throw new Error(response.status);
    }
    
};

// metodo para login() 
async function login(email, password) {
    try {
        const token = await request("auth/login", "POST", {email, password});

    localStorage.setItem("token", token.token);

    window.location.replace("dashboard.html");

    } catch (error) {
        throw error;
    }
    
}

// metodo para registrar
async function registrar(nombre, email, password) {
    await request("auth/registrar", "POST", {nombre, email, password});
    window.location.replace("login.html");
}

// metodo para cerrrar sesión
function logout() {
    localStorage.removeItem("token");

    window.location.replace("login.html");
}

// Mostramos las categorías
async function getCategorias() {
    return await request("categorias", "GET")
}

// resumen mensual (total, cantidad, desglose)
async function getResumen(mes, anio) {
    return await request(`gastos/resumen?mes=${mes}&anio=${anio}`, "GET");
}

// para ver los ultimos gastos
async function getGastos() {
    return await request('gastos', "GET")
}

// Obtenemos datos del Usuario (Nombre)
async function getPerfil() {
    return await request("auth/perfil", "GET");
}

// lista con los gastos del mes
async function getGastosPorMes(mes, anio) {
    return await request(`gastos/filtro?mes=${mes}&anio=${anio}`, "GET", )
}

// PARA GASTOS.JS

// crear gasto
async function crearGasto(descripcion, monto, fecha, categoria) {
    return await request("gastos", "POST", {descripcion, monto, fecha, categoria})
}

// buscador de gastos por texto
async function buscadorTexto(texto) {
    return await request(`gastos/buscar?texto=${texto}`, "GET")
}

// PARA ELIMINAR GASTOS
async function eliminarGasto(idGasto) {
    return await request(`gastos/${idGasto}`, "DELETE");
}

// PARA EDITAR LOS GASTOS
async function editarGasto(idGasto, descripcion, monto, fecha, categoria) {
    return await request(`gastos/${idGasto}`, "PUT", {descripcion, monto, fecha, categoria})
}

// PARA EL TOTAL POR CATEGORIA
async function getEstadisticas(mes, anio) {
    return await request(`gastos/stats?mes=${mes}&anio=${anio}`, "GET");
}

// PARA CREAR CATEGORIAS
async function crearCategoria(nombre) {
    return await request("categorias", "POST", { nombre });
}
