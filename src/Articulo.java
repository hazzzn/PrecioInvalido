public class Articulo {
    private String nombre;
    private double precio;

    public Articulo(String nombre, double precio) {
        this.nombre = nombre;
        if (precio < 0) {
            throw new PrecioInvalidoException("El precio no puede ser negativo: " + precio);
        }
        this.precio = precio;
    }

    public void actualizarPrecio(double nuevoPrecio) {
        // No hace falta poner throws, porque es no comprobada
        if (nuevoPrecio < 0) {
            throw new PrecioInvalidoException("El precio no puede ser negativo: " + nuevoPrecio);
        }
        // El precio cero SÍ está permitido
        this.precio = nuevoPrecio;
        System.out.println("Precio de " + nombre + " actualizado a " + precio + " €");
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
}

