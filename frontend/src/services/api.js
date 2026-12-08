export const API_URL = "http://localhost:8080/agro-consorcio";
// conexao externa
// export const API_URL =
//     "https://surfaces-tab-iowa-archive.trycloudflare.com/agro-consorcio";
// rodar no celular
// export const API_URL = "http://192.168.100.69:8080/agro-consorcio";

export function getToken() {
    return localStorage.getItem("token");
}

export function logout() {
    localStorage.removeItem("token");
    localStorage.removeItem("usuario");
}

