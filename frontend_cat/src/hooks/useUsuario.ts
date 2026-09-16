import { useEffect, useState } from "react";
import { recuperarUsuario } from '../service/ServicioCliente'
export function useUsuario(idUsuario: string){
    const[esAdministrador, setEsAdministrador] = useState(false);
    
    useEffect(() => {
        async function esAdministrador(){
            if(!idUsuario) return;
            
            const response = await recuperarUsuario({idUsuario: idUsuario})

            if(response.rolUsuario === "Administrador"){
                setEsAdministrador(true);
            }else{
                setEsAdministrador(false);
            }
        }

        esAdministrador();
    }, [idUsuario])

    return esAdministrador;
}