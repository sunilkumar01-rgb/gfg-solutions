class Solution {
    public int rangeBitwiseOr(int l, int r) {
        int result = l;
        // Har number ka OR lete jao jab tak r se bada na ho jaye
        // (Par ye O(r-l) ho sakta hai, isliye bitwise trick use karte hain)

        int shift = 0;
        // Trick: Jab tak dono barabar nahi hote, unhe right shift karo
        // OR me pichle bit ka koi effect nahi hota, agar dono me diff bit hai toh OR 1 dega
        while (l < r) {
            l >>= 1;
            r >>= 1;
            shift++;
        }
        // Left shift karke wapas original position par laao, aur un bits ko 1 bana do
        return (l << shift) | ((1 << shift) - 1);
    }
}