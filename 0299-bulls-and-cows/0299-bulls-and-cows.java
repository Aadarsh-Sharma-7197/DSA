class Solution {
    public String getHint(String secret, String guess) {
        int[] freq = new int[10];
        int bull = 0;
        int cow = 0;
        for(int i = 0; i < secret.length(); i++){
            if(secret.charAt(i) != guess.charAt(i))
                freq[secret.charAt(i) - '0']++;
        }
        for(int i = 0; i < secret.length(); i++){
            if(secret.charAt(i) == guess.charAt(i))
                bull++;
            else if(freq[guess.charAt(i) - '0'] > 0){
                cow++;
                freq[guess.charAt(i) - '0']--;
            }
        }
        return bull + "A" + cow + "B";
    }
}