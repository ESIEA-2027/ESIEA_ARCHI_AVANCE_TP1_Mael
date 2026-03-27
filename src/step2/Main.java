package step2;


import step2.clothe.Slip;
import step2.clothe.Sock;
import step2.human.Human;

public enum Main {
    ;

    public static void main(String[] args) {
        Human Raoul = new Human();
        Raoul.wear(new Slip());
        Raoul.wear(new Sock());
        Raoul.wear(new Sock());

        Human Jeff = new Human();

        System.out.println("Raoul " + Raoul);
        System.out.println("Jeff " + Jeff);

        Jeff.harvest("Lung");
        Jeff.transplant(Raoul.harvest("Lung"));

        System.out.println("Raoul " + Raoul);
        System.out.println("Jeff " + Jeff);
    }
}
