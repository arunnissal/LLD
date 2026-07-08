public class Main {
    public static void main(String[] args) {
        Object obj="Hello";
        System.out.println(obj);
        System.err.println(obj.hashCode()%8);
        System.err.println(obj.hashCode()%6);
    }
}
