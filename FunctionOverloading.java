public class FunctionOverloading {
    public static void sum(int a, int b){
        System.out.println(a+b);
    }

    public static void sum(int a, int b, int c){
        System.out.print(a+b+c);
    }
    public static void main(String args[]){
        sum(2,4);

        sum(2,3,4);
    }
}
