public class p1 {

    public static void main(String[] args)
    {
        int number = 12345;
        int reverse = 0;
        if(number % 10 == 0)
        {
            reverse = reverse *10 + number;
            System.out.println(reverse);
        }
    }
}