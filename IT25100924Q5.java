public class IT25100924Q5
{
    public static int add(int a, int b)
    {
        return a + b;
    }

    public static int multiply(int a, int b)
    {
        return a * b;
    }

    public static int square(int a)
    {
        return a * a;
    }

    public static void main(String[] args)
    {

        int part1 = multiply(3, 4);
        int part2 = multiply(5, 7);
        int sum1 = add(part1, part2);
        int result1 = square(sum1);

        int part3 = square(add(4, 7));
        int part4 = square(add(8, 3));
        int result2 = add(part3, part4);

        System.out.println("Result of Expression 1 = " + result1);
        System.out.println("Result of Expression 2 = " + result2);
    }
}
