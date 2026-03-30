import java.util.*;
class RemoveDuplicates{
    int solve(ArrayList<Integer> nums){
        int k=0;
        int i=0,j=0;
        while(j<nums.size()){
            if(nums.get(i)!=nums.get(j)){
                if(j-i>2) k+=2;
                else k+=j-i;
                i=j;
            }
            j++;
        }
        if(j-i>2) k+=2;
        else k+=j-i;
        
        return k;
    }
}
