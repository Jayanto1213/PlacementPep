public class Strings {
    public static void main(String[] args) {
        String s= "Java Programming";
        String s1 = new String("Java");
        String s2 = new String("Java");

        //Why? Because concat() creates a new String. It doesn't modify the original one.
        s.concat("Programming");
        //for concating
        s = s.concat(" Programming");

        System.out.println(s);

        System.out.println(s.length());
        System.out.println(s.charAt(0));
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.contains("Java"));
        System.out.println(s.substring(0,6));
        System.out.println(s1.equals(s2));
        System.out.println(s1==s2);

    }
}
