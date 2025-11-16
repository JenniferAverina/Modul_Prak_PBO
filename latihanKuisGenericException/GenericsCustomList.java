import java.util.ArrayList;

class CustomList<T extends Number> {
    private ArrayList<T> list;

    public CustomList() {
        this.list = new ArrayList<>();
    }

    //add elemen baru ke list
    public void add(T element) {
        list.add(element);
    }

    public T getTenPercentLow() {
        if (list.isEmpty()) {
            System.out.println("list masih kosong");
            return null;
        }

        list.sort((a, b) -> Double.compare(a.doubleValue(), b.doubleValue()));

        int index = (int) Math.floor((list.size() - 1) * 0.1);
        System.out.println("list tersort: " + list);
        return list.get(index); 
    }

}

public class GenericsCustomList {
    public static void main(String[] args) {
        CustomList<Number> numberList = new CustomList<>(); //bisa keluarin semua child number
        // CustomList<Integer> numberListInt = new CustomList<>(); //cmn bisa keluarin int

        numberList.add(3);
        numberList.add(50);
        numberList.add(40);
        numberList.add(100.0);
        numberList.add(5);
        numberList.add(6);
        numberList.add(7);
        numberList.add(8);
        numberList.add(9);
        numberList.add(10);

        Number low10 = numberList.getTenPercentLow();
        System.out.println("10% low (dr 10 data): " + low10);

        numberList.add(11);
        numberList.add(12);
        numberList.add(13.5);
        numberList.add(14);
        numberList.add(15.0f);
        numberList.add(16);
        numberList.add(17);
        numberList.add(18);
        numberList.add(19);
        numberList.add(20);

        Number low20 = numberList.getTenPercentLow();
        System.out.println("10% low (dari 20 data): " + low20);
    }
}