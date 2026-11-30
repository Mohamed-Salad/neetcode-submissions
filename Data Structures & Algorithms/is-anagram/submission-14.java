class Solution {
    public boolean isAnagram(String s, String t) {
        char [] scar = s.toCharArray();
        char [] tcar = t.toCharArray();
        Arrays.sort(scar);
        Arrays.sort(tcar);
        return Arrays.equals(scar,tcar);
    }
}
