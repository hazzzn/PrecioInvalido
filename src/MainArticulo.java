public class MainArticulo {
    public static void main(String[] args) {
        Articulo a = new Articulo("Camiseta", 20);

        // 1. Actualiza a un valor positivo
        a.actualizarPrecio(25.5);

        // 2. Actualiza a cero
        a.actualizarPrecio(0);

        // 3. Intenta actualizar a un valor negativo
        try {
            a.actualizarPrecio(-10);
        } catch (PrecioInvalidoException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
}

