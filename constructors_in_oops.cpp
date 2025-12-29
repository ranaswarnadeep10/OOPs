#include <iostream>
using namespace std;

class myclass
{
    public:
    myclass()
    {
        cout<<"Default constructor"<<endl;
    }
    myclass(int a)
    {
        cout<<"Parameterized constructor"<<endl;
    }   
};

int main()
{
    myclass obj1;
    myclass obj2(10);
    myclass obj3;
    return 0;
}
