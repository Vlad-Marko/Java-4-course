package druzhytskyi3.app.src.main.java.org.druzhytskyi3;

import org.druzhytskyi3.CoffeeDrink;

public class Cappuccino extends CoffeeDrink {

    private int foamLevel;

    public Cappuccino(String name, int volumeMl, double price, int temperatureC, int foamLevel) {
        super(name, volumeMl, price, temperatureC);
        setFoamLevel(foamLevel);
    }

    public int getFoamLevel() {

        return foamLevel;
    }

    public void setFoamLevel(int foamLevel) {
        if(foamLevel >= 0){
            this.foamLevel = foamLevel;
        }
    }

    @Override
    public String getDescription(){

        return super.getDescription() + "\nРівень піни: " + getFoamLevel() + "мл";
    }
}
