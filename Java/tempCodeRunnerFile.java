public class p1 {

    public static void main(String[] args)
    {
        int sum = 0;
        int number = 1234;
        for(int i = 0 ; i<=number ; i++)
        {
            if(i % 10 == 0)
            {
                sum+=i;
                System.out.println(sum);
            }
            else{
                System.out.println();
            }
        }

    }
}