import java.util.ArrayList;

public class Veterinaria {
    private DataBase dataBase;
    private String name;
    private String nit;
    private static Veterinaria instance;
    private Veterinaria(String name, String nit) {
        this.name = name;
        this.nit = nit;
        dataBase = DataBase.getInstance();
    }
    public static Veterinaria getInstance(String name, String nit) {
        if (instance == null) {
            return new Veterinaria(name, nit);
        }
        return instance;
    }

    public String mostrarVeterinario(String id){
        if(buscarVeterinario(id) == null){
            return "no existe el veterinario con el id: " + id;
        }else{
            return buscarVeterinario(id).toString();
        }
    }
    public String agregarVeterinario(String name, String id, String address, String phone) {
        if(buscarVeterinario(id) == null){
            dataBase.getVeterinarios().add(new Veterinario.Builder().name(name).id(id).address(address).phone(phone).build());
            return "Veterinario agregado con el id: " + id;
        }else{
            return "El veterinario ya existe";
        }
    }
    public String actualizarVeterinario(String name, String id, String address, String phone) {
        Veterinario vetAux = buscarVeterinario(id);
        if(vetAux == null){
            return "No existe el veterinario con el id: " + id;
        }else{
            vetAux.setName(name);
            vetAux.setAddress(address);
            vetAux.setPhone(phone);
            return "Veterinario actualizado con el id: " + id;
        }
    }
    public String eliminarVeterinario(String id) {
        Veterinario vetAux = buscarVeterinario(id);
        if(vetAux == null){
            return "No existe el veterinario con el id: " + id;
        }else{
            dataBase.getVeterinarios().remove(vetAux);
            return "Veterinario eliminado con el id: " + id;
        }
    }
    private Veterinario buscarVeterinario(String id) {
        for(Veterinario vetAux : dataBase.getVeterinarios()){
            if(vetAux.getId().equals(id)){
                return vetAux;
            }
        }
        return null;
    }
    public String getVeterinarios() {
        String aux = "";
        if(dataBase.getVeterinarios().isEmpty()){
            return "No hay veterinarios";
        }
        for(Veterinario vetAux : dataBase.getVeterinarios()){
            aux += vetAux.toString()+"\n";
        }
        return aux;
    }
    public String mostrarMascotas(){
        String aux = "";
        if(dataBase.getMascotas().isEmpty()){
            return "No hay mascotas";
        }
        for(Mascota mascotaAux : dataBase.getMascotas()){
            aux += mascotaAux.toString()+"\n";
        }
        return aux;
    }
    public String agregarMascota(String name, String age, String race){
        dataBase.getMascotas().add(new Mascota.Builder().name(name).age(age).race(race).build());
        return "Mascota agregada con exito";
    }
    public String mostrarSchnauzer(){
        String aux = "";
        if(dataBase.getMascotas().isEmpty()){
            return "No hay mascotas";
        }
        for(Mascota mascotaAux : dataBase.getMascotas()){
            if(mascotaAux.getRace().toLowerCase().equals("schnauzer")){
                aux += mascotaAux.toString()+"\n";
            }
        }
        return aux;
    }
    public String contarPinscher(){
        int contador = 0;
        if(dataBase.getMascotas().isEmpty()){
            return "No hay mascotas";
        }
        for(Mascota mascotaAux : dataBase.getMascotas()){
           if(mascotaAux.getRace().toLowerCase().equals("pinscher")){
               contador++;
           }
        }
        return "La veterinaria tiene " + contador + " pinscher(s) registrados";
    }
}
