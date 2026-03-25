import java.util.*;
import java.util.Scanner;

public static void busquedaNumerica(int[]arreglo, int value){
    long start = System.nanoTime();
    for (int i = 0; i < arreglo.length; i++) {
        if(arreglo[i] == value){
            System.out.println("pos: "+i);
            long end = System.nanoTime();
            System.out.println("time: "+(end-start));
            System.out.println(" ");
            return;
        }
    }
    System.out.println("numero no esta en lista\n");
}
public static void busquedaHash(HashMap<Integer,Integer> lista, int value){
    long start = System.nanoTime();
    for (int i : lista.values()){
        if(i == value){
            System.out.println("value: "+lista.get(value));
            long end = System.nanoTime();
            System.out.println("time: "+(end-start));
            System.out.println(" ");
            return;
        }
    }
    System.out.println("Valor no encontrado\n");
}

void main() {

    Scanner scanner = new Scanner(System.in);
    int[] listaNums = {5,10,12,124,4124,23,24125,4,23,68,9}; //Lista numerica
    HashMap<Integer, Integer> listaHash = new HashMap<>(); //Lista Hash
    listaHash.put(1,5);
    listaHash.put(2,10);
    listaHash.put(3,12);
    listaHash.put(4,89);

    System.out.println("Lista numerica (pequeña)");
    busquedaNumerica(listaNums,4);
    System.out.println("Lista Hashmap (pequeña)");
    busquedaHash(listaHash,12);

    int[] arreglo = new int[1000000];
    Random random = new Random();
    for (int i = 0; i < arreglo.length; i++) {
        arreglo[i] = random.nextInt(1000);
    }
    HashMap<Integer, Integer> hashMap = new HashMap<>();
    for (int i = 0; i < 1000000; i++) {
        hashMap.put(i,random.nextInt(1000));
    }
    System.out.println("Lista numerica (1,000,000 datos)");
    busquedaNumerica(arreglo, 1);
    System.out.println("Lista Hashmap (1,000,000 datos)");
    busquedaHash(hashMap,87);


}

