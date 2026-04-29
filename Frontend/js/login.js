async function handleLogin() {

    try {
        let inputUser = document.getElementById("email").value;
        let inputPass = document.getElementById("password").value;

        await login(inputUser, inputPass);
    } catch(error) {
        alert("Email o contraseña incorrectos.");
    }
    
}