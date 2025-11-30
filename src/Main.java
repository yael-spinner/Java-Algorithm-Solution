import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    int[] arr = {2, 1, 3, 2, 1};

    public static List<List<Integer>> increasingSubsequences(int[] arr) {
        List<List<Integer>> subsequences= new ArrayList<>();
        if (arr.length==0)return subsequences;
        List<Integer> current = new ArrayList<>();
        current.add(arr[0]);

        for (int i=1;i <arr.length; i++){
            if(arr[i]>current.get(current.size()-1)){
                current.add(arr[i]);
            }else
            {
                if (current.size() >=2){
                    subsequences.add((new ArrayList<>(current)));
                }
                current.clear();
                current.add(arr[i]);
            }
        }
        if (current.size() >=2){
            subsequences.add(current);
        }
        return subsequences;

    }
    public static void main(String[] args) {
    int[] arr = {1, 2, 3, 1, 2};
    List<List<Integer>> result =increasingSubsequences(arr);
    for (List<Integer> seq : result){
        System.out.println(seq);
    }
    }
}