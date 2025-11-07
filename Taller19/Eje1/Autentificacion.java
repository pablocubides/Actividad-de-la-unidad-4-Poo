package Taller19.Eje1;

public class Autentificacion {

   
    interface ServicioAutenticacion {
        boolean autenticar(String usuario, String contrasena);
    }

  
    static class AutenticacionLocal implements ServicioAutenticacion {
        @Override
        public boolean autenticar(String usuario, String contrasena) {
            if (usuario.equals("admin") && contrasena.equals("1234")) {
                System.out.println("Autenticación local exitosa.");
                return true;
            } else {
                System.out.println("Error: credenciales locales incorrectas.");
                return false;
            }
        }
    }

   
    static class AutenticacionOAuth implements ServicioAutenticacion {
        @Override
        public boolean autenticar(String usuario, String contrasena) {
            if (usuario.equals("0admin") && contrasena.equals("0123")) {
                System.out.println("Autenticación OAuth exitosa.");
                return true;
            } else {
                System.out.println("Error: credenciales OAuth incorrectas.");
                return false;
            }
        }
    }

  
    static class GestorAutenticacion {
        private ServicioAutenticacion servicio;

        public GestorAutenticacion(ServicioAutenticacion servicio) {
            this.servicio = servicio;
        }

        public void iniciarSesion(String usuario, String contrasena) {
            if (servicio.autenticar(usuario, contrasena)) {
                System.out.println("Inicio de sesión exitoso para: " + usuario);
            } else {
                System.out.println("Fallo en el inicio de sesión para: " + usuario);
            }
        }
   

public static void main(String[] args) {
        GestorAutenticacion gestor1 = new GestorAutenticacion(new AutenticacionLocal());
        gestor1.iniciarSesion("admin", "1234");

        System.out.println("------------------------");

        GestorAutenticacion gestor2 = new GestorAutenticacion(new AutenticacionOAuth());
        gestor2.iniciarSesion("0admin", "0123");
         } } }