import axios from 'axios'

export async function recuperaDisponibles() {
    try {
        const lisbrosRes = axios.get("http://localhost:8080/api/controladorLibros");

        return (await lisbrosRes).data;
    } catch (error) {
        console.error("error en la peticion: ", error)
    }
}

export async function recuperaporCriterio(criterio: string) {
    try {
        const respuesta = await axios.get("http://localhost:8080/api/controladorLibros/buscar", {
            params: {
                criterio: criterio
            }
        });

        return respuesta;

    } catch (error) {
        console.error("Error en la peticion", error)
    }
}