public class Main {
    public static void main(String[] args) {
        Manh manh = new Manh();
        manh.setName("Mạnh");
        System.out.println(manh.getName());
        Manh manh2 = manh;
        manh2.setName("Tiến");
        System.out.println(manh2.getName());
        System.out.println(manh.getName());
    }
}
