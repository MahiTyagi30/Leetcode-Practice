class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch>=48&&ch<=57){
                if(!list.contains(Character.getNumericValue(ch))){
                                    list.add(Character.getNumericValue(ch));


                }
            }

        }
        Collections.sort(list);
        if(list.size()>=2){
            return list.get(list.size() - 2);
        }
        return -1;
        
    }
}