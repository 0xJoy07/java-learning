package chapter9;

public class Strings {
    public static void main(String[] args) {
        // String name = "Suraj";
        // System.out.println(name);

        // String city = new String("Noida");
        // System.out.println(city);

        String name = "Suraj";

        // System.out.println(name.length());
        // System.out.println(name.charAt(0));
        // System.out.println(name.charAt(4));
        // System.out.println(name.toUpperCase());
        // System.out.println(name.toLowerCase());

        // String sentence = "I love java";
        // System.out.println(sentence.contains("java"));

        // String language = " Java Programming ";

        // System.out.println(language.startsWith("Java"));
        // System.out.println(language.endsWith("Programming"));

        // System.out.println(language.replace("Java", "Python"));
        // System.out.println(language.trim());

        // name[0] = "A"; // This will cause a compile-time error because strings are
        // immutable in Java

        // String a = new String("Java");
        // String b = new String("Java");

        // System.out.println(a == b);
        // System.out.println(a.equals(b));

        StringBuilder sb = new StringBuilder("Java");
                sb.append(" Programming");
                sb.insert(0, "Hello, ");
        sb.delete(0, 7);
        sb.reverse();
        System.out.println(sb);
    }
}
