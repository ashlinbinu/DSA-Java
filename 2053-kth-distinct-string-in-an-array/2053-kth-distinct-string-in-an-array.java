class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> l = new HashMap<>();
        for(int i = 0; i<arr.length;i++)
        {
            l.put(arr[i],l.getOrDefault(arr[i],0)+1);
        }
        for (String s : arr) {
            if (l.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
       
    }
}