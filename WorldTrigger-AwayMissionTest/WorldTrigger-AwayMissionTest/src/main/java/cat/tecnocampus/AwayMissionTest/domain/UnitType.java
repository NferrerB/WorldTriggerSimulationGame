package cat.tecnocampus.AwayMissionTest.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class UnitType {

    @Id
    private String name;
    private int movilidad;
    private int trion;
    private int ataque;
    private int defensa;
    private int evasion;
    private int soporte;
    private int tecnica;

    @ManyToMany
    private List<Trigger> triggers;

    @ManyToMany
    private List<Habilidad> habilidades;

    public UnitType(){

    }

    public String getName() {
        return name;
    }

    public int getMovilidad() {
        return movilidad;
    }
    public void setMovilidad(int movilidad) {
        this.movilidad = movilidad;
    }
    public int getTrion() {
        return trion;
    }
    public void setTrion(int trion) {
        this.trion = trion;
    }
    public int getAtaque() {
        return ataque;
    }
    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    public int getDefensa() {
        return defensa;
    }
    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }
    public int getEvasion() {
        return evasion;
    }
    public void setEvasion(int evasion) {
        this.evasion = evasion;
    }
    public int getSoporte() {
        return soporte;
    }
    public void setSoporte(int soporte) {
        this.soporte = soporte;
    }
    public int getTecnica() {
        return tecnica;
    }
    public void setTecnica(int tecnica) {
        this.tecnica = tecnica;
    }

    public List<Trigger> getTriggers() {
        return triggers;
    }

    public void addTrigger(Trigger trigger){
        this.triggers.add(trigger);
        trigger.addUser(this);
    }

    public List<Habilidad> getHabilidad() {
        return habilidades;
    }

    public void addHabilidad(Habilidad habilidad){
        this.habilidades.add(habilidad);
        habilidad.addUser(this);
    }

}
