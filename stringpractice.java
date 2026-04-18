public class StringPractice {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";

        System.out.println("Length of first string: " + str1.length());
        System.out.println("Combined string: " + str1.concat(" ").concat(str2));
        System.out.println("Uppercase: " + str1.toUpperCase());
        System.out.println("Substring (0-3): " + str1.substring(0, 3));
        System.out.println("Replace 'l' with 'z': " + str1.replace('l', 'z'));
    }
}
