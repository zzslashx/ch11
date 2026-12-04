
public class DiceLab {

    public static void main(String[] args) {

        // B1a: Roll two six-sided dice 1000 times
        Die die1 = new Die();
        Die die2 = new Die();

        int count7 = 0;

        for (int i = 0; i < 1000; i++) {
            die1.roll();
            die2.roll();

            if (die1.getValue() + die2.getValue() == 7) {
                count7++;
            }
        }

        double percentage = count7 / 1000.0 * 100;

        System.out.println("B1a:");
        System.out.println("Number of times the sum was 7: " + count7);
        System.out.println("Percentage: " + percentage + "%");


        // B1b: Roll five dice until they all match
        Die[] dice = new Die[5];

        for (int i = 0; i < dice.length; i++) {
            dice[i] = new Die();
        }

        int rolls = 0;
        boolean allMatch = false;

        while (!allMatch) {
            rolls++;

            for (int i = 0; i < dice.length; i++) {
                dice[i].roll();
            }

            allMatch = true;

            for (int i = 1; i < dice.length; i++) {
                if (!dice[0].matches(dice[i])) {
                    allMatch = false;
                }
            }
        }

        System.out.println("\nB1b:");
        System.out.println("Matching value: " + dice[0].getValue());
        System.out.println("Number of rolls: " + rolls);


        // B1c: Compare d20 and 2d6 over 10,000 trials
        Die d20 = new Die(20);
        Die d6a = new Die();
        Die d6b = new Die();

        int d20Count = 0;
        int twoD6Count = 0;

        for (int i = 0; i < 10000; i++) {

            // Roll the d20
            d20.roll();

            if (d20.getValue() >= 15) {
                d20Count++;
            }

            // Roll two six-sided dice
            d6a.roll();
            d6b.roll();

            if (d6a.getValue() + d6b.getValue() >= 9) {
                twoD6Count++;
            }
        }

        System.out.println("\nB1c:");
        System.out.println("d20 rolls of 15 or more: " + d20Count);
        System.out.println("2d6 rolls totaling 9 or more: " + twoD6Count);

        if (d20Count > twoD6Count) {
            System.out.println("A d20 roll of 15 or more is more likely.");
        } else {
            System.out.println("A 2d6 roll totaling 9 or more is more likely.");
        }
    }
}

