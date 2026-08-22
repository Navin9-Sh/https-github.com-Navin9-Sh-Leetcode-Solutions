class Solution {
    public boolean checkDivisibility(int n) {
        if(n<=9) return false;
        
        int sum = 0;
        int prod = 1;
        int temp = n;
        
        // This loop automatically handles 2, 3, 5, or even 10-digit numbers
        while (temp > 0) {
            int digit = temp % 10; // Cuts off the last digit (e.g., 6)
            sum += digit;          // Adds it to the sum
            prod *= digit;         // Multiplies it to the product
            temp /= 10;            // Drops the last digit (e.g., 11106 becomes 1110)
        }
        
        if(n%(sum+prod)==0) return true;
        else return false;
    }
}
