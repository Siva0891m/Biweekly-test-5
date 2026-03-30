import java.io.*;
import java.util.*;

class Solution {
    public int solve(ArrayList<ArrayList<Integer>> arr) {
        int prime=0,sec=0;
        
        for(int i=0;i<arr.size();i++){
            for(int j=0;j<arr.size();j++){
                if(i==j) prime+=arr.get(i).get(j);
                if(arr.size()-1==i+j) sec+=arr.get(i).get(j);
            }
        }
        int dif=Math.abs(prime-sec);
        return dif;
    }
}
