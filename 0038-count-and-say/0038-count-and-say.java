class Solution {
    public String countAndSay(int n) {
        String result="1";
        for (int k=1;k<n;k++) {
            String ans = "";
            for (int i=0;i< result.length();) {
                int count=1;
                for (int j = i + 1; j < result.length(); j++) {
                    if (result.charAt(i) == result.charAt(j)) {
                        count++;
                    } else {
                        break;
                    }
                }
                ans=ans+count+result.charAt(i);
                i=i+count;
            }
            result=ans;
        }
        return result;
    }
}
