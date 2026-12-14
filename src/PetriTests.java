public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Microbe microbe = new Microbe("Test", "Bacteria", 50, 2.0);
//1
        check("Microbe creation", microbe != null);

        boolean ate = microbe.eat(20);
//2
        check("Eating increases energy", ate && microbe.getEnergy() == 70);

        microbe.eat(50);
//3
        check("Energy maximum is 100", microbe.getEnergy() == 100);
//4
        check("Metabolism calculation", microbe.metabolism() == 6);

        Microbe weak = new Microbe("Weak", "Bacteria", 1, 2.0);

        weak.live();
//5
        check("Microbe dies from low energy", !weak.isAlive());

        PetriDish dish = new PetriDish("Test Lab", 5);
//6
        check("PetriDish creation", dish != null);

        boolean added = dish.add(microbe);
//7
        check("Adding microbe to dish", added && dish.getCount() == 1);

        dish.add(new Microbe("A", "Bacteria", 50, 1.0));
        dish.add(new Microbe("B", "Amoeba", 50, 1.0));
        dish.add(new Microbe("C", "Bacteria", 50, 1.0));
        dish.add(new Microbe("D", "Amoeba", 50, 1.0));

        boolean fullRejected = !dish.add(new Microbe("Extra", "Bacteria", 50, 1.0));
//8
        check("Dish rejects extra microbe", fullRejected && dish.getCount() == 5);
//9
        check("Get microbe by valid index", dish.get(0) == microbe);
//10
        check("Invalid index returns null", dish.get(10) == null);

        PetriDish cleanupDish = new PetriDish("Cleanup Lab", 3);

        cleanupDish.add(new Microbe("Alive", "Bacteria", 50, 1.0));
        cleanupDish.add(new Microbe("Dead", "Amoeba", 1, 2.0));

        cleanupDish.get(1).live();

        int removed = cleanupDish.removeDead();
//11
        check("Remove dead microbes", removed == 1 && cleanupDish.getCount() == 1);

        Microbe deadMicrobe = new Microbe("Dead", "Bacteria", 1, 2.0);

        deadMicrobe.live();

        boolean ateAfterDeath = deadMicrobe.eat(50);
//12
        check("Dead microbe cannot eat", !ateAfterDeath);

        Microbe invalidName = new Microbe("", "Bacteria", 50, 2.0);

        check("Invalid name becomes microbe",
            invalidName.getName().equals("microbe"));

        Microbe invalidSpecies = new Microbe("Test", "", 50, 2.0);

        check("Invalid species becomes unknown",
            invalidSpecies.getSpecies().equals("unknown"));    


        Microbe invalidEnergy = new Microbe("Test", "Bacteria", 150, 2.0);
        check("Invalid energy becomes 50", invalidEnergy.getEnergy() == 50);


        Microbe invalidSize = new Microbe("Test", "Bacteria", 50, 20.0);
        check("Invalid size becomes 1.0", invalidSize.getSize() == 1.0);


        PetriDish invalidDish = new PetriDish("", 5);
        check("Invalid label becomes dish", invalidDish.getLabel().equals("dish"));


        PetriDish invalidCapacity = new PetriDish("Test", 0);
        check("Invalid capacity becomes 10", invalidCapacity.getCapacity() == 10);    

        System.out.println("\n========== TEST RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

}

// javac -d out src/*.java
//java -cp out PetriTests

