class Solution {
    public String addBinary(String a, String b) {

        StringBuilder sb = new StringBuilder();

        int c = 0, i = a.length() - 1, j = b.length() - 1;

        while(i > -1 || j > -1 || c > 0){

            int s = c;

            if(i >= 0) s += a.charAt(i--) - '0';
            
            if(j >= 0) s += b.charAt(j--) - '0';

            sb.append(s % 2);

            c = s / 2;

        } 
        return sb.reverse().toString();
    }
}

