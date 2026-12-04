#include <stdio.h>
#include <math.h>
int main(){
    int b_num = 0;
    printf("Enter Binary Number: ");
    scanf("%d", &b_num);
    int temp = b_num;
    int size =0;
    while(temp != 0){
        size++;
        temp /= 10;
    }
    int d_num = 0;
    for(int i = 0; i < size; i++){
        temp = b_num % 10;
        d_num += temp * pow(2,i);
        b_num /= 10;
    }
    printf("The Resulting Decimal Value Is: %d", d_num);



    return 0;

}