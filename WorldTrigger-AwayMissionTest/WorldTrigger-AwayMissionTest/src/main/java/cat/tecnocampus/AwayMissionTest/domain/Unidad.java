package cat.tecnocampus.AwayMissionTest.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Unidad {

    @Id
    private int code;

    @ManyToOne
    private UnitType type;

    private int x;
    private int y;
   // private int movePoints=0;
    public Unidad(){

    }

    public Unidad(int code, UnitType type, int x, int y){
        this.code = code;
        this.type = type;
        this.x = x;
        this.y = y;
    }
    public int getCode() {
        return code;
    }
    public UnitType getType() {
        return type;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    /*
    public void reduceMovePoints(int points){
        this.movePoints += points;
    }

    public boolean checkMovePoints(int points){
        return type.getMovilidad()-this.movePoints >= points;
    }*/

}
