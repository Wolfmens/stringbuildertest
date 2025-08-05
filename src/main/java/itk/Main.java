package itk;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Hello");
        stringBuilder.append("World");
//        stringBuilder.delete(0, 7);
        stringBuilder.insert(4, "WOW");
        System.out.println(stringBuilder);

        OwnStringBuilder builder = new OwnStringBuilder();
        builder.put("Hello");
        builder.put("World");
//        builder.clearRange(0, 7);
        builder.insert(4, "WOW");
        builder.undoLastOperation();
        System.out.println(builder.result());
    }
}