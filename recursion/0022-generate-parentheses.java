import java.util.*;

class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> list=new ArrayList<>();
        paren(n*2,"",0,0,list);
        return list;
        
    }
    static void paren(int n,String str, int open, int close, List<String> list){
        if(str.length()==n){
            list.add(str);
            return;
        }
        if(open<n/2)paren(n,str+"(",open+1,close,list);
        if(close<open)paren(n,str+")",open,close+1,list);
    }
}
