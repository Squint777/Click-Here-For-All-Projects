#include <stdio.h>

int main() {

    int n = 6765;
    int j = n;
    int result = 0;
    while(j!=0){
        result = result*10 + (j%10);
        j = j/10;
    }
    if(n==result)
        printf("palindrome");
    else
        printf("not a palindrome");
    return 0;
}
