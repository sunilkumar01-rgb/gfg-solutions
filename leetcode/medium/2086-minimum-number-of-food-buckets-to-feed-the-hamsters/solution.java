class Solution {
    public int minimumBuckets(String street) {
        int n = street.length();
        int buckets = 0;
        char[] arr = street.toCharArray();
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Agar pichle ghar ke liye left me bucket laga diya tha, 
                // toh wo is ghar (H) ko bhi paani de dega.
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                
                // Warna check karo kya right me khali jagah hai?
                if (i + 1 < n && arr[i + 1] == '.') {
                    buckets++;
                    arr[i + 1] = 'B'; // Right me bucket laga do
                } 
                // Agar right me nahi hai, toh left me check karo
                else if (i - 1 >= 0 && arr[i - 1] == '.') {
                    buckets++;
                    arr[i - 1] = 'B'; // Left me bucket laga do
                } 
                // Agar dono taraf jagah nahi hai, toh -1
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}