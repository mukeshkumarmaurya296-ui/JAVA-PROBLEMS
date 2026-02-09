public class greater50{
    public static void main(String[] args) {
        for (int i = 51; ; i++) {
            if (i % 5 == 0 && i % 7 == 0) {
                System.out.println("First number greater than 50 divisible by 5 and 7: " + i);
                break;
            }
        }
    }
}