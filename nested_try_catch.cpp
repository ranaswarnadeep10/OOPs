#include <iostream>
using namespace std;

int main() {
    try {
        cout << "Outer try block entered.\n";

        try {
            cout << "Inner try block entered.\n";
            int x = 0;
            if (x == 0) {
                throw "Division by zero error in inner block!";
            }
            cout << "This line will not execute.\n";
        }
        catch (const char* msg) {
            cout << "Caught exception in inner catch: " << msg << endl;
            throw;
        }
        cout << "This line will not execute after rethrow." << endl;
    }
    catch (...) {
        cout << "Caught exception in outer catch block." << endl;
    }
    cout << "Program continues normally..." << endl;
    return 0;
}