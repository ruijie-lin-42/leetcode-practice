public class SearchA2DMatrix {

    // 给一个矩阵，矩阵的每一行都以升序排列，每一行的第一位一定大于上一行的最后一位，说白了就是拉成一条直线是按升序排列的
    static void main() {
        int[][] e1 = new int[3][];
        e1[0] = new int[]{1, 3, 5, 7};
        e1[1] = new int[]{10, 11, 16, 20};
        e1[2] = new int[]{23, 30, 34, 60};
        System.out.println("matrix=[[1,3,5,7],[10,11,16,20],[23,30,34,60]], target=3, expected: true, actual: " +
                searchMatrix(e1, 3));
        System.out.println("matrix=[[1,3,5,7],[10,11,16,20],[23,30,34,60]], target=13, expected: false, actual: " +
                searchMatrix(e1, 13));
    }

    // low就是第一个元素，high就是最后一个元素，mid照常计算，然后找的时候计算一下row和col就完事儿了
    // 0ms beats 100% 44.06mb beats 24.25%
    public static boolean searchMatrix(int[][] matrix, int target) {
        int low = 0, high = matrix.length * matrix[0].length - 1, mid, row, col;
        while (low <= high) {
            mid = low + (high - low) / 2;
            row = mid / matrix[0].length;
            col = mid % matrix[0].length;
            if (matrix[row][col] == target) return true;
            else if (matrix[row][col] > target) high = mid - 1;
            else low = mid + 1;
        }
        return false;
    }

}