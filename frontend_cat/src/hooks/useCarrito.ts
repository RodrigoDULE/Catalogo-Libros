import { useEffect, useMemo, useState } from "react";
import { AgregarItemCarrito, borraItemCarrito, carritoService } from "../service/ServicioAgregarCarrito";
import { type CarritoItemDTO } from "../models/CarritoItemDto";
import { useIniciarSesion } from "./useUsuario";
import type { DatosItemCarrtio } from "../models/DatosItemCarrito";

/*Hay una regla muy importante dentro de lo que son los hooks, estos no deben ir fuera de los componentes visuales*/
export function useCarrito(auth0Id: string, pagina: number, size: number) {
  const [items, setItems] = useState<CarritoItemDTO[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  //agregamos este para poder ejecutar el hook cada que la version cambie de valor
  const [version, setVersion] = useState(0);
  const { token } = useIniciarSesion();

  useEffect(() => {
    if (!auth0Id) return;

    let active = true;

    async function cargar() {

      setLoading(true);
      setError(null);
      try {
        const accessToken = await token();
        const data = await carritoService.obtenerItems(auth0Id, pagina, size, accessToken);
        if (active) {
          setItems(data);
        }
      } catch (err) {
        if (active) {
          setError("Error al cargar el carrito");
        }
      } finally {
        if (active) {
          setLoading(false);
        }
      }
    }

    cargar();

    return () => {
      active = false;
    };
  }, [auth0Id, pagina, size, version]);

  function recargar() {
    setVersion((valor) => valor + 1);
  }

  const total = useMemo(
    () => carritoService.calcularTotal(items),
    [items]
  );

  return { items, total, loading, error, recargar };
}

// 1. El hook debe ser síncrono (Quitamos el "async" de aquí)
export function useAgregarCarrito() {

  // 2. Instanciamos tu hook de sesión dentro del nuevo hook
  const usuario = useIniciarSesion();

  // 3. Creamos la función asíncrona internamente
  const agregarItem = async (itemAgregar: DatosItemCarrtio) => {
    if (!itemAgregar) {
      return false;
    }

    // Obtenemos el token (ahora siempre será string gracias al arreglo anterior)
    const tokenEnviar = await usuario.token();

    // Validamos que sí haya token para evitar enviar peticiones rotas
    if (!tokenEnviar) {
      console.error("No hay token disponible");
      return false;
    }

    // Hacemos la petición
    const response = await AgregarItemCarrito(itemAgregar, tokenEnviar);

    if (response) {
      return true;
    }

    return false;
  }

  const useEliminarItemCarrito = async (idLibro: number) => {
    if (idLibro < 1) {
      return false;
    }

    const accessToken = await usuario.token();
    const response = await borraItemCarrito(
      { Auth0ID: usuario.user?.sub || '', idLibro },
      accessToken
    );

    if (response) {
      return true;
    }

    return false;
  }

  return {agregarItem, useEliminarItemCarrito};

}

/*
export function useEliminarItemCarrito(idLibro: number) {
  const { user, token } = useIniciarSesion();
  const { recargar } = useCarrito(user?.sub || '', 0, 10);
  const [borradoExitoso, setBorradoExitoso] = useState(false);

  useEffect(() => {
    async function borrarLibroCarrito() {
      if (idLibro === -1) return;

      const accessToken = await token();
      const resultado = await borraItemCarrito(
        { Auth0ID: user?.sub || '', idLibro },
        accessToken
      );
      setBorradoExitoso(resultado);
      recargar()
    }

    borrarLibroCarrito();
  }, [user?.sub, idLibro]);

  return {borradoExitoso};
}*/

/*export const useEliminarItemCarrito = {
export async function borrarLibroCarrito(idLibro: number) {
  const { user, token } = useIniciarSesion();
  const [borradoExitoso, setBorradoExitoso] = useState(false);
  const { items, recargar } = useCarrito(user?.sub || '', 0, 10)

  if (idLibro === -1) return;

  const accessToken = await token();
  const resultado = await borraItemCarrito(
    { Auth0ID: user?.sub || '', idLibro },
    accessToken);

  if (resultado) {
    setBorradoExitoso(resultado);
    recargar();
  }

  return { items, borradoExitoso };
}

//}*/