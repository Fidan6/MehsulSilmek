//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Corek,Sud,Yumurta,Pendirdir");

        sb.delete(0,6);

        sb.delete(sb.length()-3,sb.length());
        System.out.println(sb.toString());
    }
}