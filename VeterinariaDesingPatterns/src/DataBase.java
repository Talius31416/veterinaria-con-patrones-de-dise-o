import java.util.ArrayList;

public class DataBase {
    private ArrayList<Mascota> mascotas;
    private ArrayList<Veterinario> veterinarios;
    private static DataBase dataBase;
    private DataBase() {
        mascotas = new ArrayList<>();
        veterinarios = new ArrayList<>();
    }
    public static DataBase getInstance() {
        if (dataBase == null) {
            dataBase = new DataBase();
        }
        return dataBase;
    }
    public ArrayList<Mascota> getMascotas() {
        return mascotas;
    }
    public ArrayList<Veterinario> getVeterinarios() {
        return veterinarios;
    }

}
