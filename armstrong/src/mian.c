#include <stdio.h>

int main(){
    int number;
    int count = 0;
    int result = 0;
    
    printf("Enter Number: ");
    scanf("%d", &number);
    int num = number;
    while(num > 0){

        num = num / 10;
        count++;
    }
    int mul = 1;
    num = number;
    for(int i = count; i > 0; i--){
        int digit = num %10;
        for(int j = count; j > 0; j--){
            mul *= digit;
        }
        result += mul;
        num /= 10;
        mul = 1;
    }
    printf("%d", result);
    return 0;
}