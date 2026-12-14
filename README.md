# Petri Lab: Grow Your First Colony

## 1. About the Program

Petri Lab is a Java program that simulates a colony of microorganisms in a Petri dish.

Each microbe has a name, species, energy, size, and generation. Microbes can eat, lose energy, die, and reproduce. The PetriDish class manages microorganisms using an array. The simulation runs for eight ticks and displays reports after each tick.

## 2. How to Compile and Run

The project requires Java 17 or newer.

Open the terminal in the project folder.

**Compile the program:**
```bash
javac -d out src/*.java
```

**Run the simulation:**
```bash
java -cp out Main
```

**Run the tests:**
```bash
java -cp out PetriTests
```

## 3. Screenshots

Screenshots of the program execution and test results are stored in the `docs/screenshots/` folder.

The screenshots demonstrate:
- The simulation running for eight ticks.
- Microorganisms reproducing and dying.
- Dead microorganisms being removed.
- All automated tests passing.

## 4. Design Decisions

The `species` field is final because a microorganism should not change its species after creation.

The `energy` and `generation` fields do not have public setters. Their values are changed only through specific methods, such as `eat()`, `live()`, and `divide()`. This helps control the program logic.

The `tick()` method saves the original number of microorganisms before processing them. This prevents newly created daughter microbes from acting during the same tick.

Arrays are used to store microorganisms instead of ArrayList, as required by the assignment.

## 5. Bug and Fix

During development, I had to check the calculations in the `divide()` method carefully. I also corrected mistakes in the code and checked the results by compiling and running the program.

After making corrections, I ran the simulation and automated tests again to make sure the program worked correctly.

## 6. AI Usage

AI tool: ChatGPT.

I used ChatGPT to understand Java concepts, receive step-by-step explanations, identify and correct programming mistakes, and understand the assignment requirements.

ChatGPT also helped me review parts of the `Microbe`, `PetriDish`, `Main`, and `PetriTests` classes and prepare test examples.

I wrote and tested the code myself and used the explanations to understand how the program works.