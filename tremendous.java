import java.util.*;
public class tremendous{
    public static void sub(int[]arr, int index, ArrayList<Integer> path) {
        if(index==arr.length){
            if(path.size()>0){
                System.out.println(path);
            }
        }
        else{
            sub(arr,index+1,path);
            path.add(arr[index]);
            sub(arr,index+1,path);
            path.remove(path.size()-1);
        }
        
    }
    public static void main(String[] args) {
        int[] arr={34,45,35,765,45,675,324,45,56,34,43,56};
        ArrayList<Integer> path=new ArrayList<>();
        sub(arr,0,path);

    }
}