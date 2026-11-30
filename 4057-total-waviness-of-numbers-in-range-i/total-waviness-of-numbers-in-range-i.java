class Solution {
    public int totalWaviness(int num1, int num2) {
        int total = 0;

        for(int i = num1 ; i <= num2 ; i++){
            String s = String.valueOf(i);

            for(int j = 1 ; j < s.length()-1 ; j++){
                char prev = s.charAt(j-1);
                char curr = s.charAt(j);
                char next = s.charAt(j+1);

                if((curr > prev && curr > next)||(curr < prev && curr < next)){
                    total++;
                }
            }
        }
return total;
    }
}
