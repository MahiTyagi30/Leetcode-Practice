class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int size=bulbs.size();
        List<Integer> list=new ArrayList<>();
        boolean[] ar=new boolean[101];
        for(int i=0;i<size;i++){
            int a=bulbs.get(i);
            ar[a]=!ar[a];
        }
        for(int i=0;i<101;i++){
            // int a=bulbs.get(i);
            if(ar[i]==true){
                list.add(i);
            }
        }
        Collections.sort(list);
        return list;
    }
}