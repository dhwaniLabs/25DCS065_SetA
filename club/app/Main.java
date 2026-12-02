
package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        // Step 1: Create memberships
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        // Print receipts
        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        }
        
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < names.length; i++) {

            Membership target = null;

            // Find member by name
            for (Membership m : members) {
                if (m.getName().equals(names[i])) {
                    target = m;
                    break;
                }
            }

            if (target != null) {

                if (target instanceof Freezable f) {

                    try {
                        f.freeze(days[i]);

                        System.out.println(
                            target.getName() + ": frozen "
                            + days[i] + " day(s)"
                        );
                    }
                    catch (FreezeLimitException e) {

                        System.out.println(
                            target.getName() + ": " + e.getMessage()
                        );
                    }
                }
                else {

                    System.out.println(
                        target.getName()
                        + ": freezing not available for "
                        + target.type()
                    );
                }
            }
        }

        double total = 0;

        for (Membership m : members) {
            total += m.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
