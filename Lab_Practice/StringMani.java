public class StringMani {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        s1.equals(s3);

        StringBuilder sb = new StringBuilder("programming");
        sb.append(" is great.");
        sb.insert(0, "fun ");
        sb.delete(0, 3);
        String n = sb.substring(0, 3);
        

        System.out.println(sb);
        System.out.println(n);

        String data = "   logid: 582103    ";
        String trimed = data.trim();
        int index = trimed.indexOf(":");
        String upper = trimed.toUpperCase();
        String lower = trimed.toLowerCase();
        System.out.println(trimed);
        String sub = trimed.substring(7,trimed.length());
        System.out.println(sub);
    }
}
