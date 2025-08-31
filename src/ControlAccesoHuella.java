import java.util.HashSet;

public class ControlAccesoHuella {

    private HashSet<String> huellas = new HashSet<>();


    public void registrarHuella(String huella){
        if(huellas.add(huella)){
            System.out.println("Huella: " + huella + " registrada.");
        } else {
            System.out.println("Error: Huella: " + huella + " ya esta registrada.");
        }
    }

    public void mostrarHuellas(){
        System.out.println("Huellas Registradas en el Sistema: " + huellas);
        System.out.println("Cantidad de huellas:" + huellas.size());
    }

    public static void main (String[] args){
        ControlAccesoHuella registro = new ControlAccesoHuella();

        registro.registrarHuella("Huellas 103");
        registro.registrarHuella("Huellas 104");
        registro.registrarHuella("Huellas 105");
        registro.registrarHuella("Huellas 103");
        registro.registrarHuella("Huellas 105");

        registro.mostrarHuellas();
    }
}
