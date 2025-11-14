import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Random rand = new Random();

        for (int i = 0; i < 100; i++) {
            list.addNode(rand.nextInt(100));
        }

        System.out.println("Data sebelum disorting");
        list.dispaly(list.head);
        System.out.println("");
        /*System.out.println("Data setelah diSorting dengan merge");
        list.head = list.mergeSort(list.head);
        list.dispaly(list.head);
        System.out.println("");*/
        list.quickSort();
        System.out.println("Data setelah diSorting dengan quick");
        list.dispaly(list.head);

        list.linierSearch(34);
        list.binarySearch(20);
        /*
        if (binary == null){
            System.out.println("Data tidak ditemukan");
        }else{
            System.out.println("Data yang anda cari : " + binary.data);
        }*/

    }
}