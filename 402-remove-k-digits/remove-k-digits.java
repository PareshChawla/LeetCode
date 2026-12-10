class Solution {
String removeKdigits(String number,int k) {
char[] stack=new char[number.length()]; int size=0;
for (int i=0;i<number.length();i++) {
char c=number.charAt(i);
while (k>0 && size>0 && stack[size-1]>c) { size--; k--; }
stack[size++]=c;
}
size-=k; int start=0;
while (start<size && stack[start]=='0') start++;
return start==size?"0":new String(stack,start,size-start);
}
}