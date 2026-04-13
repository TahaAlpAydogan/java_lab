public class GCDLoop {
    public static void main(String[] args) {
        int number1 = 1071;
        int number2 = 462;

        int result = FindGcd(number1,number2);
        System.out.println(" GCD of "+ number1 +" and "+ number2 +" is "+ result);
    }
    private static int FindGcd(int number1, int number2) {
        int reminder;
        do {
            reminder=number1 % number2;
            number1 = number2;
            number2 = reminder;
        }
        while(reminder !=0);
            return number1;

    }
}
