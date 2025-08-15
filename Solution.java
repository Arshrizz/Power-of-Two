import java.util.Scanner;
class Solution 
{
  public boolean isPowerOfFour(int n) 
  {
    if (n <= 0) return false;
    while (n % 2 == 0) n /= 2;
    return n == 1;
  }
  public static void main(String args[])
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = sc.nextInt();
    Solution sol = new Solution();
    System.out.println(sol.isPowerOfFour(num));
  }
}