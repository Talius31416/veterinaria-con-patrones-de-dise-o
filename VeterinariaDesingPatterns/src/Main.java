import javax.swing.*;

public class Main {
    private static Veterinaria veterinaria = Veterinaria.getInstance("Elcu Ramas Cotas", "666666");
    public static void main(String[] args) {
        menu();
    }
    public static void menuVeterinarios(){
        String menu[] = {"Mostrar Veterinarios", "Agregar Veterinario", "Actualizar Veterinario", "Eliminar Veterinario", "Buscar Veterinario", "Salir"};
        boolean salida = false;
        while (!salida){
            int opcion = JOptionPane.showOptionDialog(
                    null,
                    "",
                    "Que deseas hacer",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    menu,
                    menu[5]
            );
            switch (opcion){
                case 0:
                    print(veterinaria.getVeterinarios());
                    break;
                case 1:
                    print(veterinaria.agregarVeterinario(input("Ingrese el nombre del veterinario"),
                            input("Ingrese el ID del veterinario"),
                            input("Ingrese la direccion del veterinario"),
                            input("Ingrese el telefono del veterinario")));
                    break;
                case 2:
                    print(veterinaria.actualizarVeterinario(input("Ingrese el nombre del veterinario"),
                            input("Ingrese el ID del veterinario"),
                            input("Ingrese la direccion del veterinario"),
                            input("Ingrese el telefono del veterinario")
                            ));
                    break;
                case 3:
                    print(veterinaria.eliminarVeterinario(input("Ingrese el ID del veterinario")));
                    break;
                case 4:
                    print(veterinaria.mostrarVeterinario(input("Ingrese el ID del veterinario")));
                    break;
                case 5:
                    salida = true;
            }
        }
        menu();
    }

    public static void menuMascotas(){
        String menu[] = {"Mostrar Mascotas", "Agregar Mascotas", "Mostrar los Schnauzers", "Contar los pinscher", "Salir"};
        boolean salida = false;
        while (!salida){
            int opcion = JOptionPane.showOptionDialog(
                    null,
                    "",
                    "Que quieres hacer?",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    menu,
                    menu[4]
            );
            switch (opcion){
                case 0:
                    print(veterinaria.mostrarMascotas());
                    break;
                case 1:
                    print(veterinaria.agregarMascota(input("Ingrese el nombre de la mascota"),
                            input("ingrese la edad de la mascota"),
                            input("ingrese la raza de la mascota")));
                    break;
                case 2:
                    print(veterinaria.mostrarSchnauzer());
                    break;
                case 3:
                    print(veterinaria.contarPinscher());
                    break;
                case 4:
                    salida = true;
            }
        }
        menu();
    }

    public static void menu(){
        String menu[] = {"Mascotas", "Veterinarios", "Salida"};
        boolean salida = false;
        while (!salida){
            int opcion = JOptionPane.showOptionDialog(
                    null,
                    "",
                    "Que quieres hacer?",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    menu,
                    menu[2]
            );
            switch (opcion) {
                case 0:
                    menuMascotas();
                    break;
                case 1:
                    menuVeterinarios();
                    break;
                case 2:
                    System.exit(0);
            }
        }
    }
    public static void print(String string) {
        JOptionPane.showMessageDialog(null, string);
    }
    public static String input(String string) {
        return JOptionPane.showInputDialog(null, string);
    }
}