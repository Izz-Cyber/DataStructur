package Arrays;

public class ArraysDelete {
    public void delete(int []a, int index){
        /*a[index] = 0;
        System.out.println(a[index]);*/

        if (index < 0 || index > a.length){
            System.out.println("Index not Found!");
        }else {
            a[index] = 0;
        }
    }

    public void ShiftLeft_Delete(int []a, int index){
        for (int i=index; i<a.length-1; i++){
            a[i] = a[i+1];
        }
        a[a.length-1] = Integer.MIN_VALUE;
    }
}
