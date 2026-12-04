#include <stdio.h>
#include <stdlib.h>
#include <string.h>
typedef struct{
    int id;
    char name[15];
    float grade;

}Student;

int main(){
    int list_size = 1;
    Student *s = malloc(sizeof(Student) * list_size);
    FILE *fl;
    fl = fopen("C:/Users/Squin/OneDrive/Desktop/students_info.txt", "r");
    int id;
    char name[15];
    float grade;
    int student_counter = 0;
    while(fscanf(fl, "%d %s %f", &id, name, &grade) == 3){
        if(student_counter >= (list_size-1)){
            list_size *= 2;
            s = realloc(s, sizeof(Student) * list_size);
        }
        s[student_counter].id =id;
        strcpy(s[student_counter].name, name);
        s[student_counter].grade = grade;
        student_counter++;
    }
    for(int i = 0; i < student_counter; i++){
        Student *ptr = &s[i];
        printf("ID: %d, Name: %s, Grade: %.2f\n", ptr->id, ptr->name, ptr->grade);
    }
    fclose(fl);
    return 0;
}

