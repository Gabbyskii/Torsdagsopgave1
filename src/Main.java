import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // opg1 shoppingCart
        // shoppingCart();

        // opg 2 Split restaurant bill
        //restaurantBill();

        //opg 3
        //discountCalculation();

        // opg 4
       // partyPlanning();

        //opg 5
        //greeting();

        //opg 6
        //score();

        //opg 7
        //health();

        //opg 8
        //price();

        //opg 9
        //counter();

        //opg 10
        //operators();

        //opg 11
        //EcommerceProduct();

        //opg 12
        //gradeSystem();

        //opg 13
        //bookingSystem();

        //opg 14
        //fitnessTracker();

        //opg 15
        biblioteksSystem();

    }

    public static void shoppingCart() {
        double item1 = 25.50;
        double item2 = 15.00;
        double item3 = 30.00;

        double subtotal = item1 + item2 + item3;

        double taxRate = 25.0;

        double totalWithTax = subtotal + (subtotal * taxRate / 100);

        System.out.println(subtotal);

        System.out.println(totalWithTax);

    }

    public static void restaurantBill() {
        double foodBill = 450.0;
        double drinkBill = 120.0;
        double tips = 50.0;
        int people = 4;

        double totalBill = foodBill + drinkBill + tips;
        double billPerPerson = totalBill / people;

        System.out.println(billPerPerson);

    }

    public static void discountCalculation() {
        double normalPrice = 300.0;
        double discountPercentage = 20.0;
        double discounted = normalPrice - (normalPrice * discountPercentage / 100.0);
        double taxPercent = 25.0;
        double finalPrice = discounted + (discounted * taxPercent / 100.0);

        System.out.println(normalPrice);
        System.out.println(discounted);
        System.out.println(finalPrice);


    }


    public static void partyPlanning(){
       int guests = 15;
       int cupcakes = 40;

       int cupcakeForGuest = cupcakes / guests;

       int cupcakesLeft = cupcakes % guests;

        System.out.println("Each guest gets: "+ cupcakeForGuest + " cupcakes");
        System.out.println("Cupcakes left is: "+ cupcakesLeft);

    }


    public static void greeting(){
        String name = "Anna";
        int age = 20;

        StringBuilder sb = new StringBuilder();
        sb.append("Hello " + name+ "!");
        sb.append("\nYou are "+ age+ " years old.");

        System.out.println(sb);

    }

    public static void score(){
        int score = 100;
        System.out.println(score);

        score += 50;
        System.out.println(score);

        score += 25;
        System.out.println(score);

    }

    public static void health(){
        int health = 100;
        System.out.println(health);

        health -= 15;
        System.out.println("Lost health: "+health);

        health -= 20;
        System.out.println("Lost health: "+health);

    }

    public static void price(){
        double price = 50.0;
        System.out.println(price);

        price *= 2;
        System.out.println(price);

    }

    public static void counter(){
        int counter = 10;
        System.out.println(counter);

        counter++;
        System.out.println(counter);

        counter--;
        System.out.println(counter);

    }


    public static void operators(){
        int num = 10;

        num += 5;
        System.out.println(num);

        num -= 3;
        System.out.println(num);

        num++;
        System.out.println(num);

        num--;
        System.out.println(num);
    }

    public static void EcommerceProduct(){
        String item = "Laptop";
        double price = 7999.99;
        boolean itemAvailable = true;
        int itemsStocked = 15;
        double discountItem = 10.0;
        String categori = "Electronics";

        System.out.println(item+"\n"+ price +"\n"+ itemAvailable +"\n"+ itemsStocked +"\n"+ discountItem +"\n"+ categori);

    }

    public static void gradeSystem(){
        String studentName = "Anna";
        int testResults = 85;
        int assignmentPoints= 92;
        double finalGrades = 88.5;
        boolean studentPassed = true;

        System.out.println(studentName+"\n"+ testResults +"\n"+ assignmentPoints +"\n"+ finalGrades +"\n"+ studentPassed);

    }

    public static void bookingSystem(){
        String guestName = "Peter Hansen";
        int roomNumer = 204;
        int nightsSpent = 3;
        double pricePerNight = 899.00;
        boolean breakfastIncluded = true;
        double totalPrice = 2697.00;

        System.out.println(guestName+"\n"+ roomNumer +"\n"+ nightsSpent +"\n"+ pricePerNight +"\n"+ breakfastIncluded + "\n"+ totalPrice);

    }

    public static void fitnessTracker(){
        int stepsToday = 8547;
        int stepsGoal = 10000;
        double distanceInKm = 6.2;
        int caloriesBurned = 420;
        boolean dailyGoalReached = false;

        System.out.println(stepsToday+"\n"+ stepsGoal +"\n"+ distanceInKm +"\n"+ caloriesBurned +"\n"+ dailyGoalReached);

    }


    public static void biblioteksSystem(){
        String bookTitle = "Harry Potter";
        String bookAuthor = "J.K Rowling";
        String bookISBN = "9788702421019";
        int bookPages = 370;
        boolean bookForRent = true;
        String nameOfRenter = "Diana";
        String bookDueDate = "30/1/2026";
        int lateFee = 20;
        boolean bookIsBestseller = true;
        double bookRatings = 4.9;


        System.out.println(bookTitle+"\n"+ bookAuthor +"\n"+ bookISBN +"\n"+ bookPages +"\n"+ bookForRent + "\n"+ nameOfRenter
                + "\n"+ bookDueDate + "\n"+ lateFee + "\n"+ bookIsBestseller + "\n"+ bookRatings);

    }





}
