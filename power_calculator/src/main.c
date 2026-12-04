#include <stdio.h>

int main(){
    int base;
    int exponent;
    double result = 1.0;
    printf("Enter your desired base number: ");
    scanf("%d", &base);
    printf("Enter your desired exponent: ");
    scanf("%d", &exponent);
    if(exponent > 0){
        while(exponent != 0){
            result *= base;
            exponent--;
        }
    }
    else{
        while(exponent != 0){
            result /= base;
            exponent++;
        }
    }
    printf("the resulting number is %.4f: ", result);
    return 0;
}