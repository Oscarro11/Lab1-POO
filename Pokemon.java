public class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private HabilidadEspecial habilidad_especial;
    private int modificador_de_ataque;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, HabilidadEspecial habilidadEspecial){
        setAtaque(ataque);
        setDefensa(defensa);
        setHabilidad_especial(habilidadEspecial);
        setNombre(nombre);
        setTipo(tipo);
    }

    public int atacar(int defensa_enemiga, String tipo_enemigo){
        int poder_de_ataque;
        poder_de_ataque = getAtaque() - defensa_enemiga;

        if (getTipo().equals("Fuego") && tipo_enemigo.equals("Planta") || 
        getTipo().equals("Planta") && tipo_enemigo.equals("Agua") ||
        getTipo().equals("Agua") && tipo_enemigo.equals("Fuego") ||
        getTipo().equals("Electrico") && tipo_enemigo.equals("Agua")){
            poder_de_ataque += 20;
        }
        else{
            if (getTipo().equals("Planta") && tipo_enemigo.equals("Fuego") || 
            getTipo().equals("Agua") && tipo_enemigo.equals("Planta") ||
            getTipo().equals("Fuego") && tipo_enemigo.equals("Agua") ||
            getTipo().equals("Agua") && tipo_enemigo.equals("Electrico")){
                poder_de_ataque += -10;
            }
        }

        poder_de_ataque += modificador_de_ataque;
        return poder_de_ataque;
    }

    public int usarHabilidad(){
        int[] resultado = habilidad_especial.usarHabilidad();
        if (resultado[0] == 0){
            return 0;
        }
        else{
            switch (resultado[1]) {
                case 0:
                    setAtaque(getAtaque() + resultado[2]);
                    break;
                
                case 1:
                    setDefensa(getDefensa() + resultado[2]);;
                    break;

                case 2:
                    return resultado[2];

                default:
                    break;
            }
            return 1;
        }
    }

    public int getAtaque() {
        return ataque;
    }
    public int getDefensa() {
        return defensa;
    }
    public HabilidadEspecial getHabilidad_especial() {
        return habilidad_especial;
    }
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public int getModificador_de_ataque() {
        return modificador_de_ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }
    public void setHabilidad_especial(HabilidadEspecial habilidad_especial) {
        this.habilidad_especial = habilidad_especial;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setModificador_de_ataque(int modificador_de_ataque) {
        this.modificador_de_ataque = modificador_de_ataque;
    }
}
