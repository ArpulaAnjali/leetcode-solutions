class Solution {
    public boolean strongPasswordCheckerII(String password){
        if(password.length()< 8)
            return false;
        boolean low=false;
        boolean up=false;
        boolean digit=false;
        boolean special=false;
        String sp ="!@#$%^&*()-+";
        for(int i=0;i<password.length();i++){
            char ch=password.charAt(i);
            if(i>0&&ch==password.charAt(i-1))
                return false;
            if(Character.isLowerCase(ch))
                low=true;
            else if(Character.isUpperCase(ch))
                up=true;
            else if(Character.isDigit(ch))
                digit=true;
            else if(sp.contains(String.valueOf(ch)))
                special=true;
        }
        return low&&up&&digit&&special;
    }
}