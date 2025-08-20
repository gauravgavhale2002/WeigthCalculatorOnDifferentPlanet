//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
            String s=null;
        if (s != null && !s.isEmpty()) {
            // 1st way: StringBuilder
            String reversed = new StringBuilder(s).reverse().toString();
            System.out.println("Reversed: " + reversed);

            // 2nd way: Manual loop
            String rev = "";
            for (int i = s.length() - 1; i >= 0; i--) {
                rev += s.charAt(i);
            }
            System.out.println("Reversed (manual): " + rev);
        } else {
            System.out.println("String is null or empty, cannot reverse.");
        }
    }
}