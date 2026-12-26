import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SortArrayList {
    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(50);
        al.add(20);
        al.add(60);
        al.add(80);
        al.add(10);
        al.add(5);
        al.add(500);
        al.add(30);
        al.add(40);
        al.add(90);

        Comparator<Integer> c =
            (i1, i2) -> (i1 < i2) ? 1 :
                        (i1 > i2) ? -1 : 0;

        Collections.sort(al, c);

        System.out.println(al);
    }
}
