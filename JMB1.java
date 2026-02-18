import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.util.Date;

class Menu {
    // Reset
    public static final String RESET = "\u001B[0m";
    // Backgrounds
    public static final String BG_MAROON = "\u001B[48;2;122;28;28m"; // Dark Brown
    public static final String BG_BLUE = "\u001B[48;2;0;0;255m"; // BLUE  bill background
    public static final String BG_PEACH = "\u001B[48;2;251;231;221m"; // Peach Cream
    public static final String BG_WHITE = "\u001B[47m"; // White
    // Foregrounds
    public static final String FG_BLACK = "\u001B[38;2;0;0;0m"; // Black
    public static final String FG_WHITE = "\u001B[38;2;255;255;255m"; // White
    // Regular Colors
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    // Foreground Variants
    public static final String FG_DARK_BLACK = "\u001B[90m";
    public static final String FG_TRUE_BLACK = "\u001B[38;2;20;20;20m";

    int cst, cst1, cv1, cv2, cd, cr, cp, cps, cpd, ccd, sd, cic, cc, cs, cs1,csn;
    int soupChoice, drinkChoice, k, choice, ch, d;
    String cstp, cst1p, cst2p, cv1p, cv2p, cdp, crp, cpp, cpsp, cpdp, ccdp, sdp, cicp, ccp, csp, cfp, csp2p, sd1p, cs1p,csnp;
    String dp, sp;
    String choice2, choiceM;
    int b, cf, br, lb;
    String m, th, bp;
    String number;
    int digitCount;
    int pGuest, aGuest, result, guest;
    String name, date, bookingDate;
    double total_bill, amount, res, rem, gst, final_bill;
    Scanner sc = new Scanner(System.in);

    // Soup menu-------
    void soup() {

        System.out.printf(BG_MAROON + FG_WHITE+ "%-60s" +RESET+ "\n", " OPTIONS FOR SOUPS ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+ "\n", "1. Tomato Soup");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+ "\n", "2. Veg Manchow Soup");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+"\n", "3. Hot and Sour Veg Soup");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+ "\n","4. Lemon Coriander Soup");

        do {
            System.out.printf(BG_MAROON + FG_WHITE + "%-60s"+RESET+ "\n", " CHOOSE YOUR OPTION IN SOUP");
            soupChoice = sc.nextInt();
            switch (soupChoice) {
                case 1:
                    sp = " Tomato Soup";
                    System.out.println("You have selected Tomato Soup!");
                    break;
                case 2:
                    sp = " Veg Manchow Soup";
                    System.out.println("You have selected Veg Manchow Soup!");
                    break;
                case 3:
                    sp = " Hot and Sour Veg Soup";
                    System.out.println("You have selected Hot and Sour Veg Soup!");
                    break;
                case 4:
                    sp = " Lemon Coriander Soup";
                    System.out.println("You have selected Lemon Coriander Soup!");
                    break;
                default:
                    System.out.println("Invalid choice for Soup!");
                    break;
            }
        } while (soupChoice < 1 || soupChoice > 4);

    }

    // Drink menu ----------
    void Drink() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" +RESET+ "\n", " OPTIONS FOR WELCOME DRINKS ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+ "\n", "1. Orange Juice");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+ "\n", "2. Mango Juice");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+ "\n", "3. Apple Juice");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s"  +RESET+ "\n", "4. Blueberry Juice");

        do {
            System.out.printf(BG_MAROON + FG_WHITE + "%-60s" +RESET+ "\n", " CHOOSE YOUR OPTION IN WELCOME DRINKS");
            drinkChoice = sc.nextInt();
            switch (drinkChoice) {
                case 1:
                    dp = " Orange Juice";
                    System.out.println("You have selected Orange Juice!");
                    break;
                case 2:
                    dp = " Mango Juice";
                    System.out.println("You have selected Mango Juice!");
                    break;
                case 3:
                    dp = " Apple Juice";
                    System.out.println("You have selected Apple Juice!");
                    break;
                case 4:
                    dp = " Blueberry Juice";
                    System.out.println("You have selected Blueberry Juice!");
                    break;
                default:
                    System.out.println("Invalid choice for Welcome Drink!");
            }
        } while (drinkChoice < 1 || drinkChoice > 4);
    }

    // Vegetable menu --------
    void Vegetable() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s"+RESET+"\n", "VEGETABLES" );
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+ "\n", "1. Nav Ratan Korma");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+ "\n", "2. Lahori Aloo With Mutter");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+ "\n", "3. Mix Veg");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+"\n", "4. Green Chana");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+ "\n", "5. Corn Palak");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Aloo 65");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Aloo Mutter");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Aloo Capsicum");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9. Aloo Do Pyaza");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. Aloo Tomato");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Gobhi Mutter");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "12. Kadi Punjabi");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "13.Methi Mutter Malai");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "14. Haryali kofta");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "15. Chana Masala");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "16. Bhindi Masala");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "17. Dum Aloo");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "18. Gujrati Aloo");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "19. Tinda Masala");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "20. Aloo Palak");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "21.Seasonal Veg");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "22. Bhindi Do Pyaz");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "23.Veg Kolhapuri");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" +RESET+ "\n", "24. Corn Capsicum");

        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                "ENTER YOUR CHOICE IN VEGETABLE DISH(ANY TWO)");
        do {
            cv1 = sc.nextInt();

            switch (cv1) {
                case 1:
                    cv1p = " Nav Ratan Korma";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Nav Ratan Korma");
                    break;
                case 2:
                    cv1p = " Lahori Aloo With Mutter";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Lahori Aloo With Mutter");
                    break;
                case 3:
                    cv1p = " Mix Veg";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Mix Veg");
                    break;
                case 4:
                    cv1p = " Green Chana";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Green Chana");
                    break;
                case 5:
                    cv1p = " Corn Palak";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Corn Palak");
                    break;
                case 6:
                    cv1p = " Aloo 65";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo 65");
                    break;
                case 7:
                    cv1p = " Aloo Mutter";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Mutter");
                    break;
                case 8:
                    cv1p = " Aloo Capsicum";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Capsicum");
                    break;
                case 9:
                    cv1p = " Aloo Do Pyaza";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Do Pyaza");
                    break;
                case 10:
                    cv1p = " Aloo Tomato";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Tomato");
                    break;
                case 11:
                    cv1p = " Gobhi Mutter";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Gobhi Mutter");
                    break;
                case 12:
                    cv1p = " Kadi Punjabi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Kadi Punjabi");
                    break;
                case 13:
                    cv1p = " Kadi Punjabi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "Methi Mutter Malai");
                    break;
                case 14:
                    cv1p = " Haryali kofta";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Haryali kofta");
                    break;
                case 15:
                    cv1p = " Chana Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Chana Masala");
                    break;
                case 16:
                    cv1p = " Bhindi Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Bhindi Masala");
                    break;
                case 17:
                    cv1p = " Dum Aloo";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Dum Aloo");
                    break;
                case 18:
                    cv1p = " Gujrati Aloo";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Gujrati Aloo");
                    break;
                case 19:
                    cv1p = " Tinda Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Tinda Masala");
                    break;
                case 20:
                    cv1p = " Aloo Palak";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Palak");
                    break;
                case 21:
                    cv1p = " Seasonal Veg";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "Seasonal Veg");
                    break;
                case 22:
                    cv1p = " Bhindi Do Pyaz";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Bhindi Do Pyaz");
                    break;
                case 23:
                    cv1p = " Veg Kolhapuri";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "Veg Kolhapuri");
                    break;
                case 24:
                    cv1p = " Corn Capsicum";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Corn Capsicum");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                            "ENTER YOUR CHOICE IN VEGETABLE DISH AGAIN !!");
                    break;
            }
        } while (cv1 < 1 || cv1 > 24);
        do {
            do {
                cv2 = sc.nextInt();
                if (cv1 == cv2) {
                    System.out.println(RED + "Enter another vegetable dish (Don't select same vegetable)" + RESET);
                }
            } while (cv1 == cv2);
            switch (cv2) {
                case 1:
                    cv2p = " Nav Ratan Korma";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Nav Ratan Korma");
                    break;
                case 2:
                    cv2p = " Lahori Aloo With Mutter";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Lahori Aloo With Mutter");
                    break;
                case 3:
                    cv2p = " Mix Veg";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Mix Veg");
                    break;
                case 4:
                    cv2p = " Green Chana";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Green Chana");
                    break;
                case 5:
                    cv2p = " Corn Palak";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Corn Palak");
                    break;
                case 6:
                    cv2p = " Aloo 65";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo 65");
                    break;
                case 7:
                    cv2p = " Aloo Mutter";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Mutter");
                    break;
                case 8:
                    cv2p = " Aloo Capsicum";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Capsicum");
                    break;
                case 9:
                    cv2p = " Aloo Do Pyaza";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Do Pyaza");
                    break;
                case 10:
                    cv2p = " Aloo Tomato";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Tomato");
                    break;
                case 11:
                    cv2p = " Gobhi Mutter";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Gobhi Mutter");
                    break;
                case 12:
                    cv2p = " Kadi Punjabi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Kadi Punjabi");
                    break;
                case 13:
                    cv2p = " Kadi Punjabi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "Methi Mutter Malai");
                    break;
                case 14:
                    cv2p = " Haryali kofta";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Haryali kofta");
                    break;
                case 15:
                    cv2p = " Chana Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Chana Masala");
                    break;
                case 16:
                    cv2p = " Bhindi Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Bhindi Masala");
                    break;
                case 17:
                    cv2p = " Dum Aloo";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Dum Aloo");
                    break;
                case 18:
                    cv2p = " Gujrati Aloo";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Gujrati Aloo");
                    break;
                case 19:
                    cv2p = " Tinda Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Tinda Masala");
                    break;
                case 20:
                    cv2p = " Aloo Palak";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Aloo Palak");
                    break;
                case 21:
                    cv2p = " Seasonal Veg";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "Seasonal Veg");
                    break;
                case 22:
                    cv2p = " Bhindi Do Pyaz";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Bhindi Do Pyaz");
                    break;
                case 23:
                    cv2p = " Veg Kolhapuri";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "Veg Kolhapuri");
                    break;
                case 24:
                    cv2p = " Corn Capsicum";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Corn Capsicum");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    // System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                    // "ENTER YOUR CHOICE IN VEGETABLE DISH AGAIN !!");
                    break;
            }
        } while (cv2 < 1 || cv2 > 24);
    }

    // Dal menu-------------
    void Dal() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "  DAL ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Dal Fry");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Dal Tadka");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Dal Makhani");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Dal Panchrangi");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN DAL");
            cd = sc.nextInt();
            switch (cd) {
                case 1:
                    cdp = " Dal Fry";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Dal Fry");
                    break;
                case 2:
                    cdp = " Dal Tadka";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Dal Tadka");
                    break;
                case 3:
                    cdp = " Dal Makhani";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Dal Makhani");
                    break;
                case 4:
                    cdp = " Dal Panchrangi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Dal Panchrangi");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;

            }
        } while (cd < 1 || cd > 4);
    }

    // Rice menu ------------------
    void Rice() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "  RICE ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Rice");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Jeera Rice");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Green Peas Pulao");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Veg Pulao");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Veg Fried Rice");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Veg Biryani");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN RICE");
            cr = sc.nextInt();
            switch (cr) {

                case 1:
                    crp = " Rice";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Rice");
                    break;
                case 2:
                    crp = " Jeera Rice";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Jeera Rice");
                    break;
                case 3:
                    crp = "Green Peas Pulao";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Green Peas Pulao");
                    break;
                case 4:
                    crp = " Veg Pulao";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Veg Pulao");
                    break;
                case 5:
                    crp = " Veg Fried Rice";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Veg Fried Rice");
                    break;
                case 6:
                    crp = " Veg Biryani";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Veg Biryani");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (cr < 1 || cr > 6);
    }

    // Roti menu------------------------------
    void Roti() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "ROTI");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Roti");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2.Butter Paratha");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Kulcha");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Naan");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Missi Roti");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Methi Poori");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN ROTI");
            cp = sc.nextInt();
            switch (cp) {

                case 1:
                    cpp = " Roti";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Roti");
                    break;
                case 2:
                    cpp = " Butter Paratha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2.Butter Paratha");
                    break;
                case 3:
                    cpp = " Kulcha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Kulcha");
                    break;
                case 4:
                    cpp = " Naan";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Naan");
                    break;
                case 5:
                    cpp = " Missi Roti";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Missi Roti");
                    break;
                case 6:
                    cpp = " Methi Poori";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Methi Poori");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (cp < 1 || cp > 6);
    }

    // Paneer Starter menu------------------------
    void PaneerStarter() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "PANEER STARTER");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Chilli Paneer ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Paneer Tikka ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Dragon Paneer ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Paneer 65");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Paneer Pudina Tikka");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Paneer Achari Tikka");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN PANEERSTARTER");
            cps = sc.nextInt();
            switch (cps) {
                case 1:
                    cpsp = " Chilli Paneer";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Chilli Paneer ");
                    break;
                case 2:
                    cpsp = " Paneer Tikka ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Paneer Tikka ");
                    break;
                case 3:
                    cpsp = " Dragon Paneer ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Dragon Paneer ");
                    break;
                case 4:
                    cpsp = " Paneer 65";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Paneer 65");
                    break;
                case 5:
                    cpsp = " Paneer Pudina Tikka";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Paneer Pudina Tikka");
                    break;
                case 6:
                    cpsp = " Paneer Achari Tikka";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Paneer Achari Tikka");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;

            }
        } while (cps < 1 || cps > 6);

    }

    // Paneer Dish ------------------------
    void PaneerDish() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "PANEER DISH");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Paneer Butter Masala");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Paneer Punjabi");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Paneer Palak");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Paneer Matar");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Paneer Do Pyaza");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Paneer Tikka Masala");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Paneer Kadai");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Methi Paneer");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9.  Corn Paneer");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. Paneer Kolhapuri");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Paneer Chatpatta");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN PANEERDISH");
            cpd = sc.nextInt();
            switch (cpd) {

                case 1:
                    cpdp = " Paneer Butter Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Paneer Butter Masala");
                    break;
                case 2:
                    cpdp = " Paneer Punjabi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Paneer Punjabi");
                    break;
                case 3:
                    cpdp = " Paneer Palak";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Paneer Palak");
                    break;
                case 4:
                    cpdp = " Paneer Matar";
                    System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "4. Paneer Matar");
                    break;
                case 5:
                    cpdp = " Paneer Do Pyaza";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5.Paneer Do Pyaza");
                    break;
                case 6:
                    cpdp = " Paneer Tikka Masala";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Paneer Tikka Masala");
                    break;
                case 7:
                    cpdp = " Paneer Kadai";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Paneer Kadai");
                    break;
                case 8:
                    cpdp = " Methi Paneer";
                    System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "8. Methi Paneer");
                    break;
                case 9:
                    cpdp = " Corn Paneer";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9.  Corn Paneer");
                    break;
                case 10:
                    cpdp = " Paneer Kolhapuri";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. Paneer Kolhapuri");
                    break;
                case 11:
                    cpdp = " Paneer Chatpatta";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Paneer Chatpatta");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;

            }
        } while (cpd < 1 || cpd > 11);

    }

    // Curd Dish menu ------------------
    void CurdDish() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "CURD DISH");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Plain Curd ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Boondi Raita ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Mix Veg Raita");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. LOKI RAITA");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. FRUIT RAITA");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. DAHI PAPDI");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. ALOO RAITA");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN CURDDISH");
            ccd = sc.nextInt();
            switch (ccd) {

                case 1:
                    ccdp = " Plain Curd ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Plain Curd ");
                    break;
                case 2:
                    ccdp = " Boondi Raita ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Boondi Raita ");
                    break;
                case 3:
                    ccdp = " Mix Veg Raita";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Mix Veg Raita");
                    break;
                case 4:
                    ccdp = " LOKI RAITA";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. LOKI RAITA");
                    break;
                case 5:
                    ccdp = " FRUIT RAITA";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. FRUIT RAITA");
                    break;
                case 6:
                    ccdp = " DAHI PAPDI";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. DAHI PAPDI");
                    break;
                case 7:
                    ccdp = " ALOO RAITA";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. ALOO RAITA");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (ccd < 1 || ccd > 7);
    }

    // Sweets menu-----------------
    void Sweets() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "SWEETS DISH ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Gulab Jamun");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Jalebi");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Rasmalai ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Gajar Ka Halwa");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Moong Ka Halwa");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Shreekhand ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Aam Khand");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Seetaphal Basundi");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN SWEET DISH");
            sd = sc.nextInt();
            switch (sd) {
                case 1:
                    sdp = " Gulab Jamun";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Gulab Jamun");
                    break;
                case 2:
                    sdp = " Jalebi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Jalebi");
                    break;
                case 3:
                    sdp = " Rasmalai ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Rasmalai ");
                    break;
                case 4:
                    sdp = " Gajar Ka Halwa";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Gajar Ka Halwa");
                    break;
                case 5:
                    sdp = " Moong Ka Halwa";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Moong Ka Halwa");
                    break;
                case 6:
                    sdp = " Shreekhand ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Shreekhand ");
                    break;
                case 7:
                    sdp = " Aam Khand";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Aam Khand");
                    break;
                case 8:
                    sdp = " Seetaphal Basundi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Seetaphal Basundi");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (sd < 1 || sd > 8);
    }

    // IceCream menu-------------------
    void IceCream() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", " ICECREAM ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Chocolate");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Butter Scotch");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Vanilla");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Mango");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Strawberry");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN ICECREAM");
            cic = sc.nextInt();
            switch (cic) {

                case 1:
                    cicp = " Chocolate";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Chocolate");
                    break;
                case 2:
                    cicp = " Butter Scotch";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Butter Scotch");
                    break;
                case 3:
                    cicp = " Vanilla";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Vanilla");
                    break;
                case 4:
                    cicp = " Mango";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Mango");
                    break;
                case 5:
                    cicp = " Strawberry";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Strawberry");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (cic < 1 || cic > 5);
    }

    // Snacks menu-----------------
    void Snacks() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "SNACKS ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Idli/Vada Sambar");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Pav Bhaji");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Chhole Kulche");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Methi Paratha");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Stuffed Paratha");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Mooli Paratha");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Noodles");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Chhole Bhature");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9. Chhole Puri");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. Paratha With Dahi");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Aloo Paratha");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "12. Gobhi Paratha");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN SNACKS");
            cs = sc.nextInt();
            switch (cs) {

                case 1:
                    csp = "  Idli/Vada Sambar";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Idli/Vada Sambar");
                    break;
                case 2:
                    csp = "  Pav Bhaji";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Pav Bhaji");
                    break;
                case 3:
                    csp = "  Chhole Kulche";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Chhole Kulche");
                    break;
                case 4:
                    csp = "  Methi Paratha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Methi Paratha");
                    break;
                case 5:
                    csp = "  Stuffed Paratha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Stuffed Paratha");
                    break;
                case 6:
                    csp = "  Mooli Paratha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Mooli Paratha");
                    break;
                case 7:
                    csp = "  Noodles";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Noodles");
                    break;
                case 8:
                    csp = "  Chhole Bhature";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Chhole Bhature");
                    break;
                case 9:
                    csp = "  Chhole Puri";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9. Chhole Puri");
                    break;
                case 10:
                    csp = "  Paratha With Dahi";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. Paratha With Dahi");
                    break;
                case 11:
                    csp = "  Aloo Paratha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Aloo Paratha");
                    break;
                case 12:
                    csp = "  Gobhi Paratha";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "12. Gobhi Paratha");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (cs < 1 || cs > 12);
    }

    // Starter menu -------------------
    void Starter() {

        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "STARTER ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Mix Veg Pakoda");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Veg Finger");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Bread Pakoda");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Methi Kabab");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Moong Pakoda");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Dragon Aloo");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Sabudana Vada");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Finger Chips");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9. Aloo Corn Kabad");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. veg Cutlet");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Veg Kothey ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "12. Hara Bhara Kabab");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "13. Corn Chat");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "14. Aloo Chat");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "15. Sabudana chat ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "16. Veg Manchurian Dry");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "17. Tandori Manchurian ");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "18. Chinese Corn Kabab");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN STARTER");
            cst = sc.nextInt();
            switch (cst) {

                case 1:
                    cstp = " Mix Veg Pakoda";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Mix Veg Pakoda");
                    break;
                case 2:
                    cstp = " Veg Finger";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Veg Finger");
                    break;
                case 3:
                    cstp = " Bread Pakoda";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Bread Pakoda");
                    break;
                case 4:
                    cstp = " Methi Kabab";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Methi Kabab");
                    break;
                case 5:
                    cstp = " Moong Pakoda";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Moong Pakoda");
                    break;
                case 6:
                    cstp = " Dragon Aloo";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Dragon Aloo");
                    break;
                case 7:
                    cstp = " Sabudana Vada";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Sabudana Vada");
                    break;
                case 8:
                    cstp = " Finger Chips";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "8. Finger Chips");
                    break;
                case 9:
                    cstp = " Aloo Corn Kabad";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "9. Aloo Corn Kabad");
                    break;
                case 10:
                    cstp = " Veg Cutlet";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "10. Veg Cutlet");
                    break;
                case 11:
                    cstp = " Veg Kothey ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "11. Veg Kothey ");
                    break;
                case 12:
                    cstp = " Hara Bhara Kabab";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "12. Hara Bhara Kabab");
                    break;
                case 13:
                    cstp = " Corn Chat";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "13. Corn Chat");
                    break;
                case 14:
                    cstp = " Aloo Chat";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "14. Aloo Chat");
                    break;
                case 15:
                    cstp = " Sabudana chat ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "15. Sabudana chat ");
                    break;
                case 16:
                    cstp = " Veg Manchurian Dry";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "16. Veg Manchurian Dry");
                    break;
                case 17:
                    cstp = " Tandori Manchurian ";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "17. Tandori Manchurian ");
                    break;
                case 18:
                    cstp = " Chinese Corn Kabab";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "18. Chinese Corn Kabab");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;

            }
        } while (cst < 1 || cst > 18);
    }

    // Chinese menu ----------------------
    void Chinese() {
        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "CHINESE AND CONTINENTAL");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Baked Veg");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Veg Manchurian");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Veg Noodles");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Baked Palak");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Veg Singapoori Noodles");
        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Veg Fried Rice");

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "ENTER YOUR CHOICE IN CHINESE");
            cc = sc.nextInt();
            switch (cc) {

                case 1:
                    ccp = " Baked Veg";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Baked Veg");
                    break;
                case 2:
                    ccp = " Veg Manchurian";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Veg Manchurian");
                    break;
                case 3:
                    ccp = " Veg Noodles";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Veg Noodles");
                    break;
                case 4:
                    ccp = " Baked Palak";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "4. Baked Palak");
                    break;
                case 5:
                    ccp = " Veg Singapoori Noodles";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "5. Veg Singapoori Noodles");
                    break;
                case 6:
                    ccp = " Veg Fried Rice";
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. Veg Fried Rice");
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (cc < 1 || cc > 6);
    }

    // this function is to handle drink choice -----------
    void Beverage() {

        do {
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " ENTER YOUR CHOICE(1/2)");
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Soup");
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Drink");
            k = sc.nextInt();
            switch (k) {
                case 1:
                    soup();
                    break;
                case 2:
                    Drink();
                    break;
                default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
            }
        } while (k < 1 || k > 2);
    }

    // Here we are taking details of user
    void details() {
        while (true) {
            System.out.println( BLUE+ "Enter the customer name :"   +RESET);
            name = sc.nextLine().trim();
            if (name.matches("[a-zA-Z ]+$"))
                break;
            else
                System.out.println("Invalid name ! only alphabets allowed.");
        }
        do {
            System.out.println( BLUE+ "Enter your contact number :" +RESET);
           
            number = sc.nextLine();

            digitCount = 0;

            for (int i = 0; i < number.length(); i++) {
                char c = number.charAt(i);
                if (c >= '0' && c <= '9') {
                    digitCount++;
                }
            }

            if (digitCount == 10 && (number.charAt(0) == '6' || number.charAt(0) == '7' ||
                    number.charAt(0) == '8' || number.charAt(0) == '9')) {
                System.out.println(BLUE+"Valid contact number!" +RESET);
            } else {
                System.out.printf(RED + "Invalid! Contact number must have 10 digits and start with 6, 7, 8, or 9."
                        + RESET + "\n");
            }
        } while (!(digitCount == 10 && (number.charAt(0) == '6' || number.charAt(0) == '7' ||
                number.charAt(0) == '8' || number.charAt(0) == '9')));

        bookingDate = "";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        while (true) {
            System.out.print(BLUE+ "Enter Booking Date (dd/MM/yyyy): "+RESET);
            bookingDate = sc.nextLine().trim();
            try {
                Date enteredDate = sdf.parse(bookingDate); 
                Date today = new Date(); 

                
                today = sdf.parse(sdf.format(today));

                if (enteredDate.before(today)) {
                    System.out.println(RED + "Invalid! Booking date cannot be in the past." + RESET);
                } else {
                    System.out.println(BLUE+"Valid booking date: " + bookingDate +RESET);
                    break;
                }
            } catch (ParseException e) {
                System.out.println(RED + "Invalid date format! Use dd/MM/yyyy." + RESET);
            }
        }

        System.out.println(BLUE+ "Enter total guests those will attend the function : "+RESET);
        pGuest = sc.nextInt();
    }

    // Method to choose items ---------------------------

    void ChooseMenu() {
        do {
            System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "Enter Choice(1/2)");
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. VEGETARIAN MENU");
            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. BREAKFAST MENU");
            choice = sc.nextInt();
            switch (choice) {
                // VEGETARIAN MENU--------------------
                case 1: {
                    do {
                        m = "VEGETARIAN MENU";
                        System.out.printf(BG_MAROON + FG_WHITE + "%-20s" + RESET + "\n", "\t\t VEGETARIAN MENU");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. RS 310 - BASIC VEG THALI");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                "2. RS 360 - SPECIAL VEG THALI");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. RS 410 - DELUX VEG THALI");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                "4. RS 470 - MAHARAJA VEG THALI");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                "5. RS 600 - PREMIUM VEG THALI");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "6. RS 700 - ROYAL VEG THALI");
                        ch = sc.nextInt();
                        switch (ch) {
                            // BASIC VEG THALI------------------------
                            case 1: {
                                th = "BASIC VEG THALI";
                                amount = 310;
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " BASIC VEG THALI (RS 310)");

                                Beverage();
                                Vegetable();
                                Dal();
                                Rice();
                                Sweets();
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected ---BASIC VEG THALI---");
                                // Here we are dealing with null value
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink ", choice2);

                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "2 Vegetable Dish", cv1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "", cv2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Dal", cdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Rice", crp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Roti",
                                        "Roti,Naan,Butter Paratha");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Side dish",
                                        "Pickle,Salad,Papad");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Sweet dish", sdp);
                            }
                                break;
                            // SPECIAL VEG THALI ----------------------
                            case 2: {
                                th = "SPECIAL VEG THALI ";
                                amount = 360;
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " SPECIAL VEG THALI (RS 360)");

                                Beverage();
                                PaneerDish();
                                Vegetable();
                                Dal();
                                Rice();
                                do {
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            " ENTER YOUR CHOICE(1/2)");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Sweet dish");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Ice cream");
                                    d = sc.nextInt();
                                    switch (d) {
                                        case 1:
                                            Sweets();
                                            break;
                                        case 2:
                                            IceCream();
                                            break;
                                        default:
                                            System.out.println(RED + "INVALID CHOICE!" + RESET);
                                            break;
                                    }
                                } while (d < 1 || d > 2);
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected --- SPECIAL VEG THALI---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Paneer Dish", cpdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "2 Vegetable Dish", cv1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "", cv2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Dal", cdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Rice", crp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-28s %-30s" + RESET + "\n", "Roti",
                                        "Roti,Butter Naan,Butter Paratha");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Side dish",
                                        "Pickle,Salad, Papad");
                                choice2 = ((sdp != null) ? sdp : (cicp != null) ? cicp : "");

                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Sweet dish or Ice-cream ", choice2);
                            }
                                break;
                            // DELUX VEG THALI------------------------
                            case 3: {
                                th = "DELUX VEG THALI";
                                amount = 410;
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " DELUX VEG THALI (RS 410)");

                                Beverage();
                                Starter();
                                PaneerDish();
                                Vegetable();
                                CurdDish();
                                Dal();
                                Rice();
                                do {
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            " ENTER YOUR CHOICE(1/2)");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Sweet dish");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Ice cream");
                                    d = sc.nextInt();
                                    switch (d) {
                                        case 1:
                                            Sweets();
                                            break;
                                        case 2:
                                            IceCream();
                                            break;
                                        default:
                                            System.out.println(RED + "INVALID CHOICE!" + RESET);
                                            break;
                                    }
                                } while (d < 1 || d > 2);
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected --- DELUX VEG THALI---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Starter", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Paneer Dish", cpdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "2 Vegetable Dish", cv1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "", cv2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Curd Dish", ccdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Dal", cdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Rice", crp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-28s %-29s" + RESET + "\n", "Roti",
                                        "Roti,Butter Naan,Butter Paratha");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Side dish",
                                        "Pickle,Salad, Papad");
                                choice2 = ((sdp != null) ? sdp : (cicp != null) ? cicp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Sweet dish or Ice-cream ", choice2);
                            }
                                break;
                            // MAHARAJA VEG THALI-------------------
                            case 4: {
                                th = "MAHARAJA VEG THALI";
                                amount = 470;
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        "MAHARAJA VEG THALI (RS 470)");

                                Beverage();
                                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                        "ENTER YOUR CHOICE IN STARTER(ANY TWO)");
                                Starter();

                                int cst2;
                                do {
                                    cst2 = sc.nextInt();
                                    if (cst == cst2) {
                                        System.out
                                                .println(RED + "Enter another starter (Don't select same starter)"
                                                        + RESET);
                                    }
                                } while (cst == cst2);
                                switch (cst2) {
                                    case 1:
                                        cst2p = " Mix Veg Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Mix Veg Pakoda");
                                        break;
                                    case 2:
                                        cst2p = " Veg Finger";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Veg Finger");
                                        break;
                                    case 3:
                                        cst2p = " Bread Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "3. Bread Pakoda");
                                        break;
                                    case 4:
                                        cst2p = " Methi Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "4. Methi Kabab");
                                        break;
                                    case 5:
                                        cst2p = " Moong Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "5. Moong Pakoda");
                                        break;
                                    case 6:
                                        cst2p = " Dragon Aloo";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "6. Dragon Aloo");
                                        break;
                                    case 7:
                                        cst2p = " Sabudana Vada";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "7. Sabudana Vada");
                                        break;
                                    case 8:
                                        cst2p = " Finger Chips";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "8. Finger Chips");
                                        break;
                                    case 9:
                                        cst2p = " Aloo Corn Kabad";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "9. Aloo Corn Kabad");
                                        break;
                                    case 10:
                                        cst2p = "  Veg Cutlet";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "10. veg Cutlet");
                                        break;
                                    case 11:
                                        cst2p = " Veg Kothey ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "11. Veg Kothey ");
                                        break;
                                    case 12:
                                        cst2p = " Hara Bhara Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "12. Hara Bhara Kabab");
                                        break;
                                    case 13:
                                        cst2p = " Corn Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "13. Corn Chat");
                                        break;
                                    case 14:
                                        cst2p = " Aloo Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "14. Aloo Chat");
                                        break;
                                    case 15:
                                        cst2p = " Sabudana chat ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "15. Sabudana chat ");
                                        break;
                                    case 16:
                                        cst2p = " Veg Manchurian Dry";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Veg Manchurian Dry");
                                        break;
                                    case 17:
                                        cst2p = " Tandori Manchurian ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "17. Tandori Manchurian ");
                                        break;
                                    case 18:
                                        cst2p = " Chinese Corn Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Chinese Corn Kabab");
                                        break;
                                    default:
                                        System.out.println(RED + "INVALID CHOICE!" + RESET);
                                        break;

                                }
                                PaneerDish();
                                Vegetable();
                                CurdDish();
                                Dal();
                                Rice();

                                do {
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            " ENTER YOUR CHOICE(1/2/3)");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Sweet dish");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Ice cream");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Coffee");
                                    d = sc.nextInt();
                                    switch (d) {
                                        case 1:
                                            Sweets();
                                            break;
                                        case 2:
                                            IceCream();
                                            break;
                                        case 3:
                                            cfp = "Coffee";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "You Selected Coffee");
                                            break;
                                        default:
                                            System.out.println(RED + "INVALID CHOICE!" + RESET);
                                            break;
                                    }
                                } while (d < 1 || d > 3);
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected --- MAHARAJA VEG THALI---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "2 Starter", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "", cst2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Paneer Dish", cpdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "2 Vegetable Dish", cv1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "", cv2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Curd Dish", ccdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Dal", cdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Rice", crp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Roti",
                                        "Roti,Butter Naan, Paratha");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Side dish",
                                        "Pickle,Salad, Papad");
                                choice2 = ((sdp != null) ? sdp : (cicp != null) ? cicp : (cfp != null) ? cfp : "");

                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Sweet dish ,Ice-cream", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                        "or coffee ");
                            }
                                break;
                            // PREMIUM VEG THALI ---------------------
                            case 5: {
                                th = "PREMIUM VEG THALI";
                                amount = 600;                    
                         System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        "PREMIUM VEG THALI (RS 600)");

                                Beverage();
                                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                        "ENTER YOUR CHOICE IN STARTER(ANY TWO)");
                                Starter();
                                int cst2;
                                do {
                                    cst2 = sc.nextInt();
                                    if (cst == cst2) {
                                        System.out
                                                .println(RED + "Enter another starter (Don't select same starter)"
                                                        + RESET);
                                    }
                                } while (cst == cst2);
                                switch (cst2) {
                                    case 1:
                                        cst2p = " Mix Veg Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Mix Veg Pakoda");
                                        break;
                                    case 2:
                                        cst2p = " Veg Finger";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Veg Finger");
                                        break;
                                    case 3:
                                        cst2p = "  Bread Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "3. Bread Pakoda");
                                        break;
                                    case 4:
                                        cst2p = "  Methi Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "4. Methi Kabab");
                                        break;
                                    case 5:
                                        cst2p = "  Moong Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "5. Moong Pakoda");
                                        break;
                                    case 6:
                                        cst2p = "  Dragon Aloo";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "6. Dragon Aloo");
                                        break;
                                    case 7:
                                        cst2p = "  Sabudana Vada";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "7. Sabudana Vada");
                                        break;
                                    case 8:
                                        cst2p = " Finger Chips";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "8. Finger Chips");
                                        break;
                                    case 9:
                                        cst2p = "  Aloo Corn Kabad";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "9. Aloo Corn Kabad");
                                        break;
                                    case 10:
                                        cst2p = " Veg Cutlet";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "10. veg Cutlet");
                                        break;
                                    case 11:
                                        cst2p = "  Veg Kothey ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "11. Veg Kothey ");
                                        break;
                                    case 12:
                                        cst2p = "  Hara Bhara Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "12. Hara Bhara Kabab");
                                        break;
                                    case 13:
                                        cst2p = "  Corn Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "13. Corn Chat");
                                        break;
                                    case 14:
                                        cst2p = "  Aloo Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "14. Aloo Chat");
                                        break;
                                    case 15:
                                        cst2p = " Sabudana chat ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "15. Sabudana chat ");
                                        break;
                                    case 16:
                                        cst2p = " Veg Manchurian Dry";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Veg Manchurian Dry");
                                        break;
                                    case 17:
                                        cst2p = " Tandori Manchurian ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "17. Tandori Manchurian ");
                                        break;
                                    case 18:
                                        cst2p = "  Chinese Corn Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Chinese Corn Kabab");
                                        break;
                                    default:
                                        System.out.println(RED + "INVALID CHOICE!" + RESET);
                                        break;

                                }
                                PaneerStarter();
                                PaneerDish();
                                Vegetable();
                                CurdDish();
                                Dal();
                                Rice();
                                Sweets();

                                do {
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            " ENTER YOUR CHOICE(1/2)");

                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Ice cream");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Coffee");
                                    d = sc.nextInt();
                                    switch (d) {

                                        case 1:
                                            IceCream();
                                            break;
                                        case 2:
                                            cfp = "Coffee";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "You Selected Coffee");
                                            break;
                                        default:
                                            System.out.println(RED + "INVALID CHOICE!" + RESET);
                                            break;
                                    }
                                } while (d < 1 || d > 3);
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected --- PREMIUM VEG THALI---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "2 Starter", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "", cst2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Paneer Starter", cpsp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "1 Pasta(Type)",
                                        "White Sauce Pasta ");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Paneer Dish", cpdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "2 Vegetable Dish", cv1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "", cv2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Curd Dish", ccdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Dal", cdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Rice", crp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Roti",
                                        "Roti,Naan, Paratha");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Side dish",
                                        "Pickle,Salad, Papad");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Sweet dish", sdp);
                                choice2 = ((cicp != null) ? cicp : (cfp != null) ? cfp : "");

                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Ice-cream or coffee ", choice2);
                            }
                                break;
                            // ROYAL VEG THALI--------------------------
                            case 6: {
                                th = "ROYAL VEG THALI";
                                amount = 700;
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " ROYAL VEG THALI (RS 700)");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                        "ENTER YOUR CHOICE IN SOUP(ANY TWO)");

                                soup();
                                int csp2;
                                do {
                                    csp2 = sc.nextInt();
                                    if (soupChoice == csp2) {
                                        System.out.println(RED + "Enter another soup (Don't select same soup)" + RESET);
                                    }
                                } while (soupChoice == csp2);
                                switch (csp2) {
                                    case 1:
                                        csp2p = " Tomato Soup";
                                        System.out.println("You have selected Tomato Soup!");
                                        break;
                                    case 2:
                                        csp2p = " Veg Manchow Soup";
                                        System.out.println("You have selected Veg Manchow Soup!");
                                        break;
                                    case 3:
                                        csp2p = " Hot and Sour Veg Soup";
                                        System.out.println("You have selected Hot and Sour Veg Soup!");
                                        break;
                                    case 4:
                                        csp2p = " Lemon Coriander Soup";
                                        System.out.println("You have selected Lemon Coriander Soup!");
                                        break;
                                    default:
                                        System.out.println("Invalid choice for Soup!");
                                        break;

                                }
                                Drink();

                                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                        "ENTER YOUR CHOICE IN STARTER(ANY THREE)");
                                Starter();

                                do {
                                    cst1 = sc.nextInt();
                                    if (cst == cst1) {
                                        System.out
                                                .println(RED + "Enter another starter (Don't select same starter)"
                                                        + RESET);
                                    }
                                } while (cst == cst1);

                                switch (cst1) {
                                    case 1:
                                        cst1p = " Mix Veg Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Mix Veg Pakoda");
                                        break;
                                    case 2:
                                        cst1p = " Veg Finger";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Veg Finger");
                                        break;
                                    case 3:
                                        cst1p = " Bread Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "3. Bread Pakoda");
                                        break;
                                    case 4:
                                        cst1p = " Methi Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "4. Methi Kabab");
                                        break;
                                    case 5:
                                        cst1p = " Moong Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "5. Moong Pakoda");
                                        break;
                                    case 6:
                                        cst1p = " Dragon Aloo";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "6. Dragon Aloo");
                                        break;
                                    case 7:
                                        cst1p = " Sabudana Vada";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "7. Sabudana Vada");
                                        break;
                                    case 8:
                                        cst1p = " Finger Chips";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "8. Finger Chips");
                                        break;
                                    case 9:
                                        cst1p = " Aloo Corn Kabad";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "9. Aloo Corn Kabad");
                                        break;
                                    case 10:
                                        cst1p = " Veg Cutlet";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "10. Veg Cutlet");
                                        break;
                                    case 11:
                                        cst1p = " Veg Kothey ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "11. Veg Kothey ");
                                        break;
                                    case 12:
                                        cst1p = " Hara Bhara Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "12. Hara Bhara Kabab");
                                        break;
                                    case 13:
                                        cst1p = " Corn Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "13. Corn Chat");
                                        break;
                                    case 14:
                                        cst1p = " Aloo Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "14. Aloo Chat");
                                        break;
                                    case 15:
                                        cst1p = " Sabudana chat ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "15. Sabudana chat ");
                                        break;
                                    case 16:
                                        cst1p = " Veg Manchurian Dry";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Veg Manchurian Dry");
                                        break;
                                    case 17:
                                        cst1p = " Tandori Manchurian ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "17. Tandori Manchurian ");
                                        break;
                                    case 18:
                                        cst1p = " Chinese Corn Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Chinese Corn Kabab");
                                        break;
                                    default:
                                        System.out.println(RED + "INVALID CHOICE!" + RESET);
                                        break;

                                }
                                int cst2;
                                do {
                                    cst2 = sc.nextInt();
                                    if (cst == cst2 || cst2 == cst1) {
                                        System.out
                                                .println(RED + "Enter another starter (Don't select same starter)"
                                                        + RESET);
                                    }
                                } while (cst == cst2 || cst2 == cst1);

                                switch (cst2) {
                                    case 1:
                                        cst2p = " Mix Veg Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Mix Veg Pakoda");
                                        break;
                                    case 2:
                                        cst2p = " Veg Finger";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Veg Finger");
                                        break;
                                    case 3:
                                        cst2p = " Bread Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "3. Bread Pakoda");
                                        break;
                                    case 4:
                                        cst2p = " Methi Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "4. Methi Kabab");
                                        break;
                                    case 5:
                                        cst2p = " Moong Pakoda";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "5. Moong Pakoda");
                                        break;
                                    case 6:
                                        cst2p = " Dragon Aloo";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "6. Dragon Aloo");
                                        break;
                                    case 7:
                                        cst2p = " Sabudana Vada";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "7. Sabudana Vada");
                                        break;
                                    case 8:
                                        cst2p = " Finger Chips";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "8. Finger Chips");
                                        break;
                                    case 9:
                                        cst2p = " Aloo Corn Kabad";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "9. Aloo Corn Kabad");
                                        break;
                                    case 10:
                                        cst2p = " Veg Cutlet";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "10. veg Cutlet");
                                        break;
                                    case 11:
                                        cst2p = " Veg Kothey ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "11. Veg Kothey ");
                                        break;
                                    case 12:
                                        cst2p = " Hara Bhara Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "12. Hara Bhara Kabab");
                                        break;
                                    case 13:
                                        cst2p = " Corn Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "13. Corn Chat");
                                        break;
                                    case 14:
                                        cst2p = " Aloo Chat";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "14. Aloo Chat");
                                        break;
                                    case 15:
                                        cst2p = " Sabudana chat ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "15. Sabudana chat ");
                                        break;
                                    case 16:
                                        cst2p = " Veg Manchurian Dry";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Veg Manchurian Dry");
                                        break;
                                    case 17:
                                        cst2p = " Tandori Manchurian ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "17. Tandori Manchurian ");
                                        break;
                                    case 18:
                                        cst2p = " Chinese Corn Kabab";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "16. Chinese Corn Kabab");
                                        break;
                                    default:
                                        System.out.println(RED + "INVALID CHOICE!" + RESET);
                                        break;

                                }
                                PaneerStarter();
                                Chinese();
                                PaneerDish();
                                Vegetable();
                                CurdDish();
                                Dal();
                                Rice();
                                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                        "ENTER YOUR CHOICE IN SWEET DISH(ANY TWO)");
                                Sweets();
                                int sd1;
                                do {
                                    sd1 = sc.nextInt();
                                    if (sd == sd1) {
                                        System.out
                                                .println(RED + "Enter another sweet dish (Don't select same sweet dish)"
                                                        + RESET);
                                    }
                                } while (sd == sd1);
                                switch (sd1) {
                                    case 1:
                                        sd1p = " Gulab Jamun";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Gulab Jamun");
                                        break;
                                    case 2:
                                        sd1p = " Jalebi";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Jalebi");
                                        break;
                                    case 3:
                                        sd1p = " Rasmalai ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "3. Rasmalai ");
                                        break;
                                    case 4:
                                        sd1p = " Gajar Ka Halwa";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "4. Gajar Ka Halwa");
                                        break;
                                    case 5:
                                        sd1p = " Moong Ka Halwa";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "5. Moong Ka Halwa");
                                        break;
                                    case 6:
                                        sd1p = " Shreekhand ";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "6. Shreekhand ");
                                        break;
                                    case 7:
                                        sd1p = " Aam Khand";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "7. Aam Khand");
                                        break;
                                    case 8:
                                        sd1p = " Seetaphal Basundi";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "8. Seetaphal Basundi");
                                        break;
                                    default:
                                        System.out.println(RED + "INVALID CHOICE!" + RESET);
                                        break;
                                }
                                IceCream();
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected --- ROYAL VEG THALI---");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-28s " + RESET + "\n",
                                        "2 Soup", sp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "", csp2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Welcome drink", dp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "3 Starter", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "", cst1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "", cst2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Paneer Starter", cpsp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Chinese item", ccp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Paneer Dish", cpdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "2 Vegetable Dish", cv1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "", cv2p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Curd Dish", ccdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Dal", cdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Rice", crp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Roti",
                                        "Roti,Naan, Paratha");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "Side dish",
                                        "Pickle,Salad, Papad");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "2 Sweet dish", sdp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "", sd1p);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Ice-cream ", cicp);
                            }
                                break;
                            default:
                                System.out.println(RED + "INVALID CHOICE!" + RESET);
                                break;
                        }
                    } while (ch < 1 || ch > 6);
                }
                    break;
               // BREAKFAST MENU ------------------------------
                case 2: {

                    m = "BREAKFAST MENU";
                    System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "Enter Choice(1/2)");
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1. Normal BreakFast");
                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "2. Only For Ladies");
                    ch = sc.nextInt();
                    switch (ch) {
                        case 1:
                            System.out.printf(BG_MAROON + FG_WHITE + "%-20s" + RESET + "\n", "\t\t  BREAKFAST MENU");
                            System.out.printf(BG_MAROON + FG_WHITE + "%-20s %-20s %-18s" + RESET + "\n",
                                    "1.Basic- Rs.200/-",
                                    "2.Classic- Rs.230/-", "3.Bumper- Rs.250/-");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-20s %-20s %-18s" + RESET + "\n", "1 Poha",
                                    "1 Poha",
                                    "1 Poha");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-20s %-20s %-18s" + RESET + "\n", "1 Jalebi",
                                    "1 Jalebi",
                                    "1 Jalebi");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-20s %-20s %-18s" + RESET + "\n", "1 Bread Item",
                                    "1 Bread Item", "1 Bread Item");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-20s %-20s %-18s" + RESET + "\n",
                                    "1 Tea or Coffee",
                                    "1 Heavy Snacks", "2 Heavy Snacks");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-20s %-20s %-18s" + RESET + "\n", "",
                                    "1 Tea or Coffee",
                                    "1 Tea or Coffee");

                            do {
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "Enter Choice(1/2/3)");
                                b = sc.nextInt();

                                m="Normal Breakfast";
                                switch (b) {
                                    case 1:
                                        bp = "Basic Breakfast";
                                        amount = 200;
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                                " Basic- Rs.200/-");
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                                "Enter Choice(1/2)");
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Tea ");
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Coffee");
                                        cf = sc.nextInt();
                                        cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                                "1 Tea or Coffee", cfp);

                                        break;
                                    case 2:
                                        bp = "Classic Breakfast";
                                        amount = 230;
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                                " Classic- Rs.230/-");
                                        Snacks();
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                                "Enter Choice(1/2)");
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Tea ");
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Coffee");
                                        cf = sc.nextInt();
                                        cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                                "1 Tea or Coffee", cfp);

                                        break;
                                    case 3:
                                        bp = "Bumper Breakfast";
                                        amount = 250;
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-59s " + RESET + "\n",
                                                " Bumper- Rs.250/-");
                                        Snacks();
                                        do {
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "ENTER YOUR 2nd CHOICE IN SNACKS");
                                            cs1 = sc.nextInt();
                                            switch (cs1) {

                                                case 1:
                                                    cs1p = "  Idli/Vada Sambar";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "1. Idli/Vada Sambar");
                                                    break;
                                                case 2:
                                                    cs1p = "  Pav Bhaji";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "2. Pav Bhaji");
                                                    break;
                                                case 3:
                                                    cs1p = "  Chhole Kulche";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "3. Chhole Kulche");
                                                    break;
                                                case 4:
                                                    cs1p = "  Methi Paratha";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "4. Methi Paratha");
                                                    break;
                                                case 5:
                                                    cs1p = "  Stuffed Paratha";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "5. Stuffed Paratha");
                                                    break;
                                                case 6:
                                                    cs1p = "  Mooli Paratha";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "6. Mooli Paratha");
                                                    break;
                                                case 7:
                                                    cs1p = "  Noodles";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "7. Noodles");
                                                    break;
                                                case 8:
                                                    cs1p = "  Chhole Bhature";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "8. Chhole Bhature");
                                                    break;
                                                case 9:
                                                    cs1p = "  Chhole Puri";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "9. Chhole Puri");
                                                    break;
                                                case 10:
                                                    cs1p = "  Paratha With Dahi";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "10. Paratha With Dahi");
                                                    break;
                                                case 11:
                                                    cs1p = "  Aloo Paratha";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "11. Aloo Paratha");
                                                    break;
                                                case 12:
                                                    cs1p = "  Gobhi Paratha";
                                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                            "12. Gobhi Paratha");
                                                    break;
                                                default:
                                                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                                                    break;
                                            }
                                        } while (cs1 < 1 || cs1 > 12 || cs == cs1);
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cs1p);
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                                "Enter Choice(1/2)");
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "1. Tea ");
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                "2. Coffee");
                                        cf = sc.nextInt();
                                        cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                                "1 Tea or Coffee", cfp);

                                        break;
                                    default:
                                        System.out.printf(BG_PEACH + RED + "%-60s" + RESET + "\n", "Invalid Choice");
                                        break;
                                }
                            } while (b < 1 || b > 3);
                            break;
                            case 2:
                            m="Only for Ladies";
                            System.out.printf(BG_MAROON + FG_WHITE + "%-20s" + RESET + "\n",
                                    "\t Only for Ladies:(Timing 4 to 6pm)");
                            //System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "Enter Your timing");
                            // tm = sc.nextInt();
                           //  System.out.printf(BG_MAROON + FG_WHITE + "%-60s " + RESET + "\n",tm);
                            System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "Enter Choice(1/2/3)");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                    "1. RS 250 - BASIC BREAKFAST");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                    "2. RS 300 - CLASSIC BREAKFAST");
                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                    "3. RS 350 - BUMBER BREAKFAST");
                            ch = sc.nextInt();
                            switch (ch) {
                                case 1:
                                    bp="BASIC BREAKFAST";
                                    amount=250;
                                    System.out.printf(BG_MAROON + FG_WHITE + "%-59s " + RESET + "\n",
                                            "BASIC BREAKFAST - Rs.250/-");
                                    Beverage();
                                    choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                            "1 Soup or Welcome Drink: ", choice2);
                                    Snacks();
                                    Starter();
                                    Sweets();
                                        System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                            "Enter Choice(1/2)");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            "1. Tea ");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            "2. Coffee");
                                    cf = sc.nextInt();
                                    cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                 

                                    System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected --- BASIC BREAKFAST ---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Snacks", csp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "1 Stater", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Sweet dish", sdp);   
                                         cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                                "1 Tea or Coffee", cfp);
                                    break;
                                // System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                // "1 Tea or Coffee", cfp);
                                case 2:
                                     bp="CLASSIC BREAKFAST";
                                     amount =300;
                                    System.out.printf(BG_MAROON + FG_WHITE + "%-59s " + RESET + "\n",
                                            "CLASSIC BREAKFAST - Rs.300/-");
                                    Beverage();
                                    choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                            "1 Soup or Welcome Drink: ", choice2);

                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            "ENTER YOUR CHOICE IN SNACK (ANY TWO)");
                                    Snacks();
                                    int csn;
                                    do {
                                        csn = sc.nextInt();
                                        if (cs == csn) {
                                            System.out
                                                    .println(RED
                                                            + "Enter another sweet dish (Don't select same sweet dish)"
                                                            + RESET);
                                        }
                                    } while (cs == csn);
                                    switch (cs) {
                                        case 1:
                                            csnp = "  Idli/Vada Sambar";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "1. Idli/Vada Sambar");
                                            break;
                                        case 2:
                                            csnp = "  Pav Bhaji";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "2. Pav Bhaji");
                                            break;
                                        case 3:
                                            csnp = "  Chhole Kulche";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "3. Chhole Kulche");
                                            break;
                                        case 4:
                                            csnp = "  Methi Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "4. Methi Paratha");
                                            break;
                                        case 5:
                                            csnp = "  Stuffed Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "5. Stuffed Paratha");
                                            break;
                                        case 6:
                                            csnp = "  Mooli Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "6. Mooli Paratha");
                                            break;
                                        case 7:
                                            csnp = "  Noodles";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "7. Noodles");
                                            break;
                                        case 8:
                                            csnp = "  Chhole Bhature";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "8. Chhole Bhature");
                                            break;
                                        case 9:
                                            csnp = "  Chhole Puri";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "9. Chhole Puri");
                                            break;
                                        case 10:
                                            csnp = "  Paratha With Dahi";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "10. Paratha With Dahi");
                                            break;
                                        case 11:
                                            csnp = "  Aloo Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "11. Aloo Paratha");
                                            break;
                                        case 12:
                                            csnp = "  Gobhi Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "12. Gobhi Paratha");
                                            break;
                                        default:
                                            System.out.println(RED + "INVALID CHOICE!" + RESET);
                                            break;
                                    }

                                    Starter();
                                    Sweets();
                                 
                                           System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected ---CLASSIC BREAKFAST---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-20s %-20s %-18s" + RESET + "\n",
                                        "2 Snacks", csp,csnp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "1 Stater", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Sweet dish", sdp);   
                                         cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                                "1 Tea or Coffee", cfp);
                                    break;
                                case 3:
                                   bp ="BUMBER BREAKFAST ";
                                   amount=350;
                                    System.out.printf(BG_MAROON + FG_WHITE + "%-59s " + RESET + "\n",
                                            "BUMBER BREAKFAST - Rs.350/-");
                                    Beverage();
                                    choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                            "1 Soup or Welcome Drink: ", choice2);
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            "ENTER YOUR CHOICE IN SNACK (ANY TWO)");
                                    Snacks();

                                    do {
                                        csn = sc.nextInt();
                                        if (cs == csn) {
                                            System.out
                                                    .println(RED
                                                            + "Enter another sweet dish (Don't select same sweet dish)"
                                                            + RESET);
                                        }
                                    } while (cs == csn);
                                    switch (cs) {
                                        case 1:

                                            csnp = "  Idli/Vada Sambar";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "1. Idli/Vada Sambar");
                                            break;
                                        case 2:
                                            csnp = "  Pav Bhaji";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "2. Pav Bhaji");
                                            break;
                                        case 3:
                                            csnp = "  Chhole Kulche";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "3. Chhole Kulche");
                                            break;
                                        case 4:
                                            csnp = "  Methi Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "4. Methi Paratha");
                                            break;
                                        case 5:
                                            csnp = "  Stuffed Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "5. Stuffed Paratha");
                                            break;
                                        case 6:
                                            csnp = "  Mooli Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "6. Mooli Paratha");
                                            break;
                                        case 7:
                                            csnp = "  Noodles";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "7. Noodles");
                                            break;
                                        case 8:
                                            csnp = "  Chhole Bhature";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "8. Chhole Bhature");
                                            break;
                                        case 9:
                                            csnp = "  Chhole Puri";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "9. Chhole Puri");
                                            break;
                                        case 10:
                                            csnp = "  Paratha With Dahi";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "10. Paratha With Dahi");
                                            break;
                                        case 11:
                                            csnp = "  Aloo Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "11. Aloo Paratha");
                                            break;
                                        case 12:
                                            csnp = "  Gobhi Paratha";
                                            System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                                    "12. Gobhi Paratha");
                                            break;
                                        default:
                                            System.out.println(RED + "INVALID CHOICE!" + RESET);
                                            break;
                                    }
                                    Starter();
                                    PaneerStarter();
                                    Sweets();
                                    System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                            "Enter Choice(1/2)");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            "1. Tea ");
                                    System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                            "2. Coffee");
                                    cf = sc.nextInt();
                                    cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n",
                                        " You selected ---BUMBER BREAKFAST---");
                                choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                        "1 Soup or Welcome Drink: ", choice2);
                                System.out.printf(BG_PEACH + FG_BLACK + "\"%-20s %-20s %-18s" + RESET + "\n",
                                        "2 Snacks", csp,csnp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "1 Stater", cstp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n", "1 Paneer Starter", cpsp);
                                System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n",
                                        "1 Sweet dish", sdp);   
                                         cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                                        System.out.printf(BG_PEACH + FG_BLACK + "%-30s %-29s" + RESET + "\n",
                                                "1 Tea or Coffee", cfp);
                                    
                                    break;

                                 }
                            }
                       }
                    break;
                     default:
                    System.out.println(RED + "INVALID CHOICE!" + RESET);
                    break;
                  }
              } while (choice < 1 || choice > 2);
             }


    void calculation() {

        System.out.println("Enter actual number of guest attended function : ");
        aGuest = sc.nextInt();

        if (pGuest >= aGuest) {

            total_bill = amount * pGuest;
        } else if (pGuest < aGuest) {

            res = pGuest * 0.10;
            rem = aGuest - res;
            if (pGuest < rem) {

                total_bill = amount * pGuest + amount * (aGuest - (pGuest + res));
            } else
                total_bill = amount * pGuest;
        }
        gst = total_bill * 0.18;
        final_bill = total_bill + gst;

    }
    void display(){
        System.out.println();
        System.out.printf(BG_BLUE + FG_WHITE + "%39s %20s" + RESET + "\n", "Jain Mithai Bhandar", "");
        System.out.printf(BG_BLUE + FG_WHITE + "%40s %19s" + RESET + "\n", "Palasia,Indore(M.P.)", "");
        System.out.printf(BG_BLUE + FG_WHITE + "%60s" + RESET + "\n", "");
        System.out.printf(BG_BLUE + FG_WHITE + "%60s" + RESET + "\n", "");
        System.out.printf(BG_BLUE + FG_WHITE + "%-8s %-20s %-9s %-20s" + RESET + "\n", "Name :", name, "Number :",
            number);
       // System.out.printf(BLUE+ "NAME:" ,name,"number ",number +RESET);
        System.out.printf(BG_BLUE + FG_WHITE + "%-20s %-39s" + RESET + "\n", "Booking Date :", bookingDate);
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n",
                "------------------------------------------------------------");
        System.out.printf(BG_PEACH + FG_BLACK + "%30s %29s" + RESET + "\n", "TOTAL BILL", "");
        System.out.printf(BG_BLUE + FG_WHITE + "%60s" + RESET + "\n", "");
        System.out.printf(BG_BLUE + FG_WHITE + "%-20s %-19s %-19s" + RESET + "\n", "  Item Name", "Price",
                "Quantity");
        System.out.printf(BG_BLUE + FG_WHITE + "%60s" + RESET + "\n", "");
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n", "");
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n",
                "------------------------------------------------------------");
        guest = (pGuest > aGuest) ? pGuest : aGuest;
        System.out.printf(BG_PEACH + BLUE + "%-20s %-20s %-18s" + RESET + "\n", m, amount, guest);
        switch (choice) {
            case 1:
                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", th);
                System.out.printf(BG_BLUE + FG_WHITE + "%-60s" + RESET + "\n", "Items-----");
                switch (ch) {

                    case 1:
                        choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", crp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Roti,Naan,Butter Paratha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Pickle,Salad,Papad");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", sdp);
                        break;
                    case 2:
                        choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", crp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                " Roti,Butter Naan,Butter Paratha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Pickle,Salad, Papad");
                        choice2 = ((sdp != null) ? sdp : (cicp != null) ? cicp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        break;
                    case 3:
                        choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cstp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", ccdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", crp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n",
                                " Roti,Butter Naan,Butter Paratha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Pickle,Salad, Papad");
                        choice2 = ((sdp != null) ? sdp : (cicp != null) ? cicp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        break;
                    case 4:
                        choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cstp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cst2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", ccdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", crp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Roti,Butter Naan, Paratha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Pickle,Salad, Papad");
                        choice2 = ((sdp != null) ? sdp : (cicp != null) ? cicp : (cfp != null) ? cfp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        break;
                    case 5:
                        choice2 = (sp != null) ? sp : ((dp != null) ? dp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cstp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cst2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpsp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " White Sauce Pasta ");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", ccdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", crp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Roti,Naan, Paratha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Pickle,Salad, Papad");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", sdp);
                        choice2 = ((cicp != null) ? cicp : (cfp != null) ? cfp : "");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", choice2);
                        break;
                    case 6:
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", sp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", csp2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", dp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cstp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cst1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cst2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpsp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", ccp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cpdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cv2p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", ccdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", crp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Roti,Naan, Paratha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", " Pickle,Salad, Papad");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", sdp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", sd1p);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cicp);
                        break;
                }

                break;
            case 2:
                System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", bp);
                System.out.printf(BG_MAROON + FG_WHITE + "%-60s" + RESET + "\n", "Items-----");
                switch (b) {

                    case 1:
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1 Poha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1 Jalebi");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "  Bread Pakoda");
                        cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cfp);

                        break;
                    case 2:
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1 Poha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1 Jalebi");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "  Sandwich");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", csp);
                        cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cfp);
                        break;
                    case 3:
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1 Poha");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "1 Jalebi");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", "  Crambled Cutlet");
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", csp);
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cs1p);
                        cfp = (cf == 1) ? "  Tea" : (cf == 2) ? "  Coffee" : "";
                        System.out.printf(BG_PEACH + FG_BLACK + "%-60s" + RESET + "\n", cfp);
                        break;
                    default:
                        System.out.println(RED + "INVALID CHOICE!" + RESET);
                        break;

                }

                break;
        }
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n", "");
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n",
                "------------------------------------------------------------");
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n", "");
        System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "BILL", total_bill);
        System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "Extra bill",  (pGuest + amount * (aGuest - (pGuest + res))));
        System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "GST(18%)", gst);
        System.out.printf(BG_PEACH + FG_BLACK + "%-29s %-30s" + RESET + "\n", "T0TAL BILL", final_bill);
        System.out.printf(BG_PEACH + FG_BLACK + "%60s" + RESET + "\n",
                "------------------------------------------------------------");
        System.out.printf(BG_BLUE + FG_BLACK+ "%40s %19s" + RESET + "\n", "THANK YOU FOR VISITING JMB!!", "");
    }
}
// Main class from where we are calling Menu
// class---------------------------------
class JMB1 {
    public static void main(String[] args) {

        Menu obj = new Menu();
        obj.details();
        obj.ChooseMenu();
        obj.calculation();
        obj.display();
    }
}
