import java.util.ArrayList;
import java.util.List;

public class PascalTriangle {
    public static void main(String[] args){
        System.out.println(generate(5).toString());
    }
    public static List<List<Integer>> generate(int numRows) {
        if(numRows == 1){
            return List.of(List.of(1));
        }
        List<List<Integer>> t = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            t.add(new ArrayList<>());
            for (int j = 0; j < i + 1; j++) {
                if(j == 0 || j == i){
                    t.get(i).add(1);
                }else{
                    t.get(i).add(t.get(i - 1).get(j - 1) + t.get(i - 1).get(j));
                }
            }
        }
        return t;
    }
    public static List<Integer> getRow(int rowIndex) {
        if(rowIndex == 0){
            return List.of(1);
        }
        List<List<Integer>> t = new ArrayList<>();
        for (int i = 0; i < rowIndex + 1; i++) {
            t.add(new ArrayList<>());
            for (int j = 0; j < i + 1; j++) {
                if(j == 0 || j == i){
                    t.get(i).add(1);
                }else{
                    t.get(i).add(t.get(i - 1).get(j - 1) + t.get(i - 1).get(j));
                }
            }
        }
        return t.get(rowIndex);
    }
}
