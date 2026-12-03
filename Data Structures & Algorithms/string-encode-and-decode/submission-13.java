class Solution {

    public String encode(List<String> strs) {
        if(strs.size()==0) return "";
        List<Integer> storeCount = new ArrayList<>();
        for(String words : strs) storeCount.add(words.length());
        StringBuilder build = new StringBuilder ();
        for(int count:storeCount){
            build.append(count).append(",");
        }
        build.append("#");
        for(String words:strs) build.append(words);

        return build.toString();
    }

    public List<String> decode(String str) {
        if(str == null || str.length() == 0) return new ArrayList<>();
        List<String> res = new ArrayList<>();
        List<Integer> extract = new ArrayList<>();
        int hash = str.indexOf("#");
        for(String part : str.substring(0,hash).split(",")) {extract.add(Integer.parseInt(part));}
        int pos = hash +1;
        for(int size : extract){
            res.add(str.substring(pos,pos+size));
            pos+=size;
        }
    return res;}
}
