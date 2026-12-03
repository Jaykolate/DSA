class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        backtrack(s,0,0,"",ans);
        return ans;
    }

    void backtrack(String s,int index,int count,String path,List<String> ans){

        if(count == 4){
            if(index == s.length()){
                
                    ans.add(path.substring(0,path.length()-1));
                    
                }return;
        }

        for(int len = 1;len<=3;len++){
            if(index+len > s.length())
                break;


            String part = s.substring(index,index+len);

            if(part.length()> 1 && part.charAt(0) == '0'){
                continue;
            }
            int num = Integer.parseInt(part);

            if (num > 255)
                continue;

            backtrack(s,index+len,count+1,path+part+ ".",ans);
        }


    }
}