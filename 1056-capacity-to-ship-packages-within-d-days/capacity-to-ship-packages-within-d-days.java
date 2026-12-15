class Solution {
int shipWithinDays(int[] weights,int days) {
long left=0,right=0;
for (int x:weights) { left=Math.max(left,x); right+=x; }
while (left<right) {
long capacity=left+(right-left)/2,load=0; int used=1;
for (int x:weights) {
if (load+x>capacity) { used++; load=0; }
load+=x;
}
if (used<=days) right=capacity; else left=capacity+1;
}
return Math.toIntExact(left);
}
}