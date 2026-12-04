#include <stdio.h>
#include <math.h>
int main(){
    int number;
    int state = 0;
    printf("Enter A Number: ");
    scanf("%d", &number);
    int sqr_num = (int)sqrt(number);
    for(int i = 2; i <= sqr_num; i++){
        if(number%i == 0){
            state = 1;
            break;
        }
    }
    if(state == 1)
        printf("Its Not Prime Number");
    else
        printf("Its A Prime Number");
    return 0;
}