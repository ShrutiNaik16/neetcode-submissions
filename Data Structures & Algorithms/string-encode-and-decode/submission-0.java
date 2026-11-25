class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder("");

        for(String str : strs){
            result.append(str.length()).append("#").append(str);
        }

        return result.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        for(int i =0; i< str.length();i++){
            int start = i;
            while(str.charAt(i)!='#')
                i++;
            Integer length = Integer.parseInt(str.substring(start,i));
            System.out.println(length);
            result.add(str.substring(i+1,i+1+length));
            i = i+length;
        }
    return result;
    }
}
