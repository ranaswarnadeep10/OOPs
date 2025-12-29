#include<iostream>
using namespace std;
class stud{
    private:
    int sub1, sub2, sub3, rollno;
    char name[30], dept[3];
    public:
    void avgmark();
    void getdata();
    void display();
};

void stud::avgmark(){
    float avg;
    avg=(sub1+sub2+sub3)/3;
    cout<<"Average mark is: "<<avg<<endl;
}

void stud::getdata(){
    cout<<"Enter name: ";
    cin>>name;
    cout<<"Enter roll number: ";
    cin>>rollno;
    cout<<"Enter department: ";
    cin>>dept;
    cout<<"Enter marks in 3 subjects: ";
    cin>>sub1>>sub2>>sub3;
}
void stud::display(){
    cout<<"Name: "<<name<<endl;
    cout<<"Roll number: "<<rollno<<endl;
    cout<<"Department: "<<dept<<endl;
    cout<<"Marks in 3 subjects: "<<sub1<<" "<<sub2<<" "<<sub3<<endl;
    avgmark();
}
int main(){
    stud s1;
    s1.getdata();
    s1.display();
    return 0;
}