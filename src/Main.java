public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Vlad's Laboratory", 10);

        Microbe microbe1 = new Microbe("Vlad", "Bacteria", 90, 2.0);
        dish.add(microbe1);
      
        Microbe microbe2 = new Microbe("Sultan", "Amoeba", 50, 1.6);
        dish.add(microbe2);

        Microbe microbe3 = new Microbe("Ramilka", "Gay" , 80 , 1.7);
        dish.add(microbe3);

        Microbe microbe4 = new Microbe("Damir", "Paramecium", 80, 1.5);
        dish.add(microbe4);

        Microbe microbe5 = new Microbe("Abyl", "Bacteria", 40, 1.7);
        dish.add(microbe5); 

        Microbe deadman = new Microbe("Deadman", "Bacteria", 1, 2.0);
        dish.add(deadman);

        for (int i = 1; i <= 8; i++) {
            System.out.println("\n========== TICK " + i + " ==========");

            if (i == 3 || i == 6) {
                dish.feedAll(30);
            }

            int daughters = dish.tick();

            System.out.println("New microbes: " + daughters);

            dish.printReport();
        }

        int removed = dish.removeDead();

        System.out.println("\nRemoved dead microbes: " + removed);
        dish.printReport();

        System.out.println("\n========== FINAL REPORT ==========");

        System.out.println(dish);

        System.out.println("Strongest microbe: " + dish.strongest());

        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());


    }
}
        

