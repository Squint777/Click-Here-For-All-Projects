#include <stdio.h>

int main(){
    int length;
    printf("Enter The Desired Fibonacci Sequence Length: ");
    scanf("%d", &length);
    int first = 0;
    int second = 1;
    for(int i = 0; i <= length; i++){
        printf("%d, ", second);
        int result = first + second;
        first = second;
        second = result;
    }
    return 0;
}