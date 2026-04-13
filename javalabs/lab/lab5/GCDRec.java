public class GCDRec {
    public static void main(String[] args) {
        int number1 = 1071;
        int number2 = 462;

        int result = FindGcd(number1,number2);
        System.out.println(" GCD of "+ number1 +" and "+ number2 +" is "+ result);
    }
    private static int FindGcd(int number1, int number2) {
        //base n1%n2 == 0 return n2
        int reminder = number1 % number2;
        if (reminder == 0) {
            return number2;
        }

        return  FindGcd(number2, reminder);
    }
    //recursive definition
    //FindGCD(n1,n2) = FindGCD(n2,number1%number2)
}
