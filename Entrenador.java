public class Entrenador {
    private Pokemon[] pokemons_entrenador;
    private boolean[] pokemons_disponibles = {true, true, true, true};
    private int rondas_ganadas = 0;
    private int rondas_perdidas = 0;
    private Pokemon pokemon_actual;

    public Entrenador(Pokemon pokemon1, Pokemon pokemon2, Pokemon pokemon3, Pokemon pokemon4){
        setpokemons_entrenador(new Pokemon[]{pokemon1, pokemon2, pokemon3, pokemon4});
    }

    public int elegirPokemon(String nombre){
        for (int i=0; i<4; i++){
            if (pokemons_entrenador[i].getNombre().equals(nombre) && pokemons_disponibles[i]){
                pokemons_disponibles[i] = false;
                setPokemon_actual(pokemons_entrenador[i]);
                return 1;
            }
        }
        return 0;
    }

    public int atacar(int defensa_enemiga, String tipo_enemigo){
        return getPokemon_actual().atacar(defensa_enemiga, tipo_enemigo);
    }

    public int usarHabilidad(){
        return getPokemon_actual().usarHabilidad();
    }

    public String consultarStats(){
        String msj1 = "El pokemon actual es " + getPokemon_actual().getNombre() + ", el cual tiene " + getPokemon_actual().getAtaque() + " de ataque y " + getPokemon_actual().getDefensa() + " de defensa";
        String msj2 = "El resultado del proximo ataque tiene un modificador de: " + getPokemon_actual().getModificador_de_ataque();
        return msj1 + "\n" + msj2;
    }

    public int[] consultarResultados(){
        return new int[]{getRondas_ganadas(), getRondas_perdidas()};
    }

    public Pokemon[] getPokemons_entrenador() {
        return pokemons_entrenador;
    }
    public int getRondas_ganadas() {
        return rondas_ganadas;
    }
    public int getRondas_perdidas() {
        return rondas_perdidas;
    }
    public boolean[] getPokemons_disponibles() {
        return pokemons_disponibles;
    }
    public Pokemon getPokemon_actual() {
        return pokemon_actual;
    }

    public void setpokemons_entrenador(Pokemon[] pokemons_entrenador) {
        this.pokemons_entrenador = pokemons_entrenador;
    }
    public void setRondas_ganadas(int rondas_ganadas) {
        this.rondas_ganadas = rondas_ganadas;
    }
    public void setRondas_perdidas(int rondas_perdidas) {
        this.rondas_perdidas = rondas_perdidas;
    }
    public void setPokemon_actual(Pokemon pokemon_actual) {
        this.pokemon_actual = pokemon_actual;
    }
    public void setPokemons_disponibles(boolean[] pokemons_disponibles) {
        this.pokemons_disponibles = pokemons_disponibles;
    }
}
