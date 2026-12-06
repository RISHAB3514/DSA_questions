class Solution{
    public boolean isPalindrome(int x){
     if(x<0){
        return false;
     }
     int n=x;
     int revNumber=0;
     while(n>0){
        int d=n%10;
        revNumber=revNumber*10 + d;
        n=n/10;
     }
     if (x==revNumber){
        return true;
     }
    else{
        return false;
    } 
}
 }