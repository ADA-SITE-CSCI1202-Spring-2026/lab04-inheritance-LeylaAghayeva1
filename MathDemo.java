public class MathDemo {
    public static int min(int a, int b){
        if (a < b){
            return a;
        } else {
            return b;
        }
    }
    public static int max(int a, int b){
        if (a > b){
            return a;
        } else {
            return b;
        }
    }
    public static int sum(int[] args){
        int total = 0;
        for (int i = 0; i < args.length; i++){
            total += args[i];
        }
        return total;
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        System.out.println("Min: " + MathDemo.min(a, b));
        System.out.println("Max: " + MathDemo.max(a, b));
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Sum: " + MathDemo.sum(numbers));
    }
}
