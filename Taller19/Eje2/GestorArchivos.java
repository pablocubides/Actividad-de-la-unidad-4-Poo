package Taller19.Eje2;

public class GestorArchivos {


    interface Almacenamiento {
        void guardarArchivo(String nombreArchivo, String contenido);
        String recuperarArchivo(String nombreArchivo);
    }

 
    class AlmacenamientoLocal implements Almacenamiento {
        @Override
        public void guardarArchivo(String nombreArchivo, String contenido) {
            System.out.println("Guardando archivo '" + nombreArchivo + "' en almacenamiento local.");
        }

        @Override
        public String recuperarArchivo(String nombreArchivo) {
            System.out.println("Recuperando archivo '" + nombreArchivo + "' del almacenamiento local.");
            return "Contenido local: " + nombreArchivo;
        }
    }

    class AlmacenamientoNube implements Almacenamiento {
        @Override
        public void guardarArchivo(String nombreArchivo, String contenido) {
            System.out.println("Guardando archivo '" + nombreArchivo + "' en la nube.");
        }

        @Override
        public String recuperarArchivo(String nombreArchivo) {
            System.out.println("Recuperando archivo '" + nombreArchivo + "' de la nube.");
            return "Contenido de la nube: " + nombreArchivo;
        }
    }

    private Almacenamiento almacenamiento;

    
    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void guardar(String nombreArchivo, String contenido) {
        almacenamiento.guardarArchivo(nombreArchivo, contenido);
    }

    public void recuperar(String nombreArchivo) {
        String contenido = almacenamiento.recuperarArchivo(nombreArchivo);
        System.out.println("Contenido obtenido: " + contenido);
    }


    public static void main(String[] args) {
        GestorArchivos gestor = new GestorArchivos(new GestorArchivos(null).new AlmacenamientoLocal());
        gestor.guardar("a1-.txt", "Almacenamiento Local");
        gestor.recuperar("a1.txt");

        GestorArchivos gestorNube = new GestorArchivos(new GestorArchivos(null).new AlmacenamientoNube());
        gestorNube.guardar("a2.txt", "Almacenamiento Nube");
        gestorNube.recuperar("a2.txt");
    }
}