import { useEffect, useState } from "react";
import { recuperaDisponiblesPaginacion, recuperaporCriterio } from "../service/servicioLibros";

export function useTodosLibros(paginacion: number, criterio: string) {
    const [libros, setLibros] = useState<any[]>([]);


    useEffect(() => {
        async function recuperaPaginacion() {
                const response = await recuperaDisponiblesPaginacion(
                    {
                        numeroPagina: paginacion,
                        numeroLibros: 12
                    })

                if (response) {
                    setLibros(response.content)
                }
        }

        async function recuperaCriterio() {
            const response = await recuperaporCriterio(criterio)
            if (response) {
                setLibros(response ||[])
            }
        }

        if(criterio === ""){
            recuperaPaginacion()
        }else{
            recuperaCriterio()
        }

    }, [paginacion, criterio])


    return libros;
}
