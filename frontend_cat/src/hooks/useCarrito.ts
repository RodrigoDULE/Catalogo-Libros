import { useEffect, useMemo, useState } from "react";
import { carritoService } from "../service/ServicioAgregarCarrito";
import {type CarritoItemDTO } from "../models/CarritoItemDto";

export function useCarrito(auth0Id: string, pagina: number, size: number) {
  const [items, setItems] = useState<CarritoItemDTO[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  
  //agregamos este para poder ejecutar el hook cada que la version cambie de valor
  const [version, setVersion] = useState(0);

  useEffect(() => {
    if (!auth0Id) return;

    let active = true;

    async function cargar() {
      setLoading(true);
      setError(null);
      try {
        const data = await carritoService.obtenerItems(auth0Id, pagina, size);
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