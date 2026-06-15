import org.hibernate.annotations.Synchronize;
import org.hibernate.sql.ast.tree.expression.JsonObjectAggUniqueKeysBehavior;

import java.util.*;

public class MyExcpetion extends CheckNumber {
    private static final String R1 = "Hello";
    private static final String R2 = "hi";

    static void main(String args[]) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int currentSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1; i < nums.length; i++) {

            currentSum = Math.max(nums[i],
                    currentSum + nums[i]);

            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println(maxSum);
    }
}