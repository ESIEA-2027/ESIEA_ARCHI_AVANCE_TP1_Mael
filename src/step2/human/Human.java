package step2.human;

import step2.clothe.Clothe;
import step2.organ.Heart;
import step2.organ.Lung;
import step2.organ.Organ;

import java.util.ArrayList;
import java.util.List;

public class Human {
    private final List<Clothe> clothes = new ArrayList<>();
    private final List<Organ> organs = new ArrayList<>();

    public Human() {
        this.organs.add(new Heart());
        this.organs.add(new Lung());
        this.organs.add(new Lung());
    }

    public void wear(final Clothe clothe) {
        if (this.clothes.contains(clothe)) return;
        this.clothes.add(clothe);
    }

    public Organ harvest(final String name) {
        for (Organ organ : this.organs) {
            if (organ.is(name)) {
                this.organs.remove(organ);
                return organ;
            }
        }
        return null;
    }

    public void transplant(final Organ organ) {
        this.organs.add(organ);
    }

    @Override
    public String toString() {
        return "Human{" +
            "clothes=" + this.clothes +
            ", organs=" + this.organs +
            '}';
    }
}
