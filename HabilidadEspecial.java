import java.util.Random;

public class HabilidadEspecial {
    private String nombre;
    private int[] efecto = {0, 0};
    private double probabilidad_de_exito;

    public HabilidadEspecial(String nombre, int proposito, int cantidad_modificador, float probabilidad_de_exito){
        int[] efecto_nuevo = {proposito, cantidad_modificador};
        setEfecto(efecto_nuevo);
        setNombre(nombre);
        setProbabilidad_de_exito(probabilidad_de_exito);
    }

    public int[] usarHabilidad(){
        Random numberGenerator = new Random();
        if (numberGenerator.nextDouble()*100 >= getProbabilidad_de_exito()){
            return new int[]{1, getEfecto()[0], getEfecto()[1]};
        }
        else{
            return new int[]{0, getEfecto()[0], getEfecto()[1]};
        }
    }

    public int[] getEfecto() {
        return efecto;
    }
    public String getNombre() {
        return nombre;
    }
    public double getProbabilidad_de_exito() {
        return probabilidad_de_exito;
    }

    public void setEfecto(int[] efecto) {
        this.efecto = efecto;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setProbabilidad_de_exito(float probabilidad_de_exito) {
        this.probabilidad_de_exito = probabilidad_de_exito;
    }
}
