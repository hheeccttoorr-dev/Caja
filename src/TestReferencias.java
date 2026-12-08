//Clase de prueba del ejercicio 6
public class TestReferencias {

    /*
     Antes de ejecutar, creo que se mostrará:
     modificar(caja): la caja pasa a contener "modificada"
     reasignar(caja): la caja sigue con "modificada" (no cambia a "nueva")
     incrementar(numero): el número sigue siendo 5
     cambiar el contenido con b: a muestra "revistas"
     c = null: salta una NullPointerException
     */

    // Cambia el contenido de la caja que recibe
    public static void modificar(Caja c) {
        c.setContenido("modificada");
    }

    // Asigna una caja nueva al parámetro
    public static void reasignar(Caja c) {
        c = new Caja("nueva");
    }

    // Suma 10 al número recibido (solo a la copia)
    public static void incrementar(int n) {
        n = n + 10;
    }

    public static void main(String[] args) {

        // Llamamos a los tres métodos y mostramos el resultado
        Caja caja = new Caja("original");
        int numero = 5;

        modificar(caja);
        System.out.println("Después de modificar: " + caja.getContenido());

        reasignar(caja);
        System.out.println("Después de reasignar: " + caja.getContenido());

        incrementar(numero);
        System.out.println("Después de incrementar: " + numero);

        // Dos variables que apuntan al mismo objeto
        Caja a = new Caja("libros");
        Caja b = a;
        b.setContenido("revistas");
        System.out.println("Contenido de a: " + a.getContenido());
        // Ha cambiado a porque a y b apuntan a la MISMA caja,
        // "Caja b = a" no crea una caja nueva, solo copia la referencia

        // Llamar a un método sobre null provoca una excepción
        Caja c = null;
        try {
            c.getContenido();
        } catch (NullPointerException e) {
            System.out.println("Se ha producido un error durante la ejecución");
        }

        /*
         * ¿Por qué reasignar no afecta a la variable original y modificar sí?
         * Java pasa los parámetros por valor: el método recibe una copia de la referencia.
         * En modificar, la copia apunta al mismo objeto, así que cambiamos ese objeto.
         * En reasignar, solo hacemos que la copia apunte a otro objeto,
         * la variable original sigue apuntando al de antes.
         */
    }
}
