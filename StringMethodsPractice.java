public class StringMethodsPractice {
    public static void main(String[] args) {

//        1.Length()Method:
        String str1 = "Hello";
        String str2 = "Java Programming";

        System.out.println("Length of 'Hello': " + str1.length());
        System.out.println("Length of 'Java Programming': " + str2.length());
//


//       2.charAt(int index)Method
        String text = "Hello World";

        System.out.println("Character at index 0: " + text.charAt(0));
        System.out.println("Character at index 1: " + text.charAt(1));
        System.out.println("Character at index 6: " + text.charAt(6));

//        3.indexOf(char ch)Method
        String t = "Hello World";

        System.out.println("First 'l' at index: " + t.indexOf('l'));
        System.out.println("First 'o' at index: " + t.indexOf('o'));


        String s = "  Java Programming  ";

        System.out.println("Original: '" + s + "'");
        System.out.println("Trimmed: '" + s.trim() + "'");
        System.out.println("Upper: " + s.toUpperCase());
        System.out.println("Lower: " + s.toLowerCase());
        System.out.println("Substring: " + s.substring(2, 6));
        System.out.println("Contains 'Pro': " + s.contains("Pro"));
        System.out.println("Replace: " + s.replace("Java", "Python"));
        System.out.println("Length: " + s.length());
        System.out.println("Char at 5: " + s.charAt(5));
        System.out.println("Starts with '  J': " + s.startsWith("  J"));
        System.out.println("Split Example: " + s.trim().split(" ")[0]);
    }
}
