class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int res=c-'0';
                System.out.println(res);
                if(res>max){
                    max2=max;
                max=res;
                }
             if(res < max && res>max2){
                max2=Math.max(res,max2);
             }

            }
        }
        if(max2==Integer.MIN_VALUE){
            return -1;
        }
        return max2;
    }
}