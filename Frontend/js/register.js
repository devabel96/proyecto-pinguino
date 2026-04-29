document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("btnRegister")
        .addEventListener("click", handleRegister);
})

async function handleRegister() {
    let nombreUser = document.getElementById("nombreRegistro").value;
    let emailUser = document.getElementById("emailRegistro").value;
    let passUser = document.getElementById("passRegistro").value;

    if (!nombreUser || !emailUser || !passUser) {
        alert("⚠️ Rellena todos los campos");
        return;
    }

    try {
            await registrar(nombreUser, emailUser, passUser);
            alert("✅Registro exitoso");
       } catch(e) {
        console.log(e);
            alert("⚠️Error de formato")
       }
}