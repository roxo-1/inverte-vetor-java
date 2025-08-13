import java.util.Arrays;

public class Inverte{
    public static void main(String[] args){
        int []v = {1,2,3,4,5,6,7,8,9,10};
        inverte(v);
        System.out.println(Arrays.toString(v));
    }

    private static void inverte(int[] v){
        int esq = 0,
            dir = v.length - 1;
        while(esq<dir){
            trocar(v, esq, dir);
            esq++;dir--;
        }
    }

    private static void trocar(int[] v, int esq, int dir){
        int aux = v[esq];
        v[esq] = v[dir];

        v[dir] = aux;
    }
}