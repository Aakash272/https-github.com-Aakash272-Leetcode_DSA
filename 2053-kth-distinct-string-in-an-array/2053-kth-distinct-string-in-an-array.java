class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String, Integer> res = new LinkedHashMap<>();

        for (int i = 0; i < arr.length; i++) {
            res.put(arr[i], res.getOrDefault(arr[i], 0) + 1);
        }

        int count = 0;

        for (Map.Entry<String, Integer> a : res.entrySet()) {

            if (a.getValue() == 1) {
                count++;

                if (count == k) {
                    return a.getKey();
                }
            }
        }

        return "";
    }
}