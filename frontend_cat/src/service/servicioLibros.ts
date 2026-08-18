import axios from 'axios'

export async function recuperaDisponibles() {

    try {
        const lisbrosRes = axios.get("http://localhost:8080/api/controladorLibros");

        return (await lisbrosRes).data;
    } catch (error) {
        console.error("error en la peticion: ", error)
    }


}