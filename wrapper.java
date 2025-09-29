
import java.util.ArrayList;

public class wrapper {
    public static void main(String[] args){
        ArrayList<String >names = new ArrayList<>();
        names.add("Rahul");
        names.add("raj");
        names.add("deepak");
        names.add("dip");
        names.add("Rashi");
        System.out.println(names);
        System.out.println(names.get(0));
        System.out.println(names.get(1));
        System.out.println(names);
        System.out.println("size of the list:"+names.size());
        System.out.println(names.contains("Rahul"));
        System.out.println(names.isEmpty());
        names.set(2,"Subhi");







    }
}