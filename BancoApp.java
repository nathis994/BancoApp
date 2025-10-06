/**
 * Clase principal del sistema bancario móvil.
 * <p>
 * Esta aplicación simula un inicio de sesión con usuario y contraseña
 * para acceder a los servicios del banco de forma segura.
 * </p>
 * 
 * @author Juan
 * @version 1.0
 */
public class BancoApp {

    /**
     * Constructor por defecto de la clase BancoApp.
     */
    public BancoApp() {
        // Constructor vacío
    }

    /**
     * Método principal que ejecuta la aplicación.
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        String usuario = "admin";
        String contrasena = "1234";

        if (iniciarSesion(usuario, contrasena)) {
            System.out.println("✅ Inicio de sesión exitoso. Bienvenido al Banco Móvil.");
        } else {
            System.out.println("❌ Usuario o contraseña incorrectos.");
        }
    }

    /**
     * Método que valida las credenciales del usuario.
     * @param usuario nombre del usuario
     * @param contrasena contraseña del usuario
     * @return true si las credenciales son correctas, false en caso contrario
     */
    public static boolean iniciarSesion(String usuario, String contrasena) {
        return usuario.equals("admin") && contrasena.equals("1234");
    }
}
