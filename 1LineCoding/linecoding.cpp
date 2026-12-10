
#include <iostream>
#include <string>
using namespace std;

int main() {
    string data;

    cout << "Enter binary data: ";
    cin >> data;

    cout << "\nUnipolar NRZ: ";
    for (char b : data)
        cout << (b == '1' ? "+1 " : "0 ");

    cout << "\nPolar NRZ-L: ";
    for (char b : data)
        cout << (b == '1' ? "+1 " : "-1 ");

    cout << "\nNRZ-I: ";
    int level = -1;
    for (char b : data) {
        if (b == '1') level = -level;
        cout << level << " ";
    }

    cout << "\nBipolar AMI: ";
    level = -1;
    for (char b : data) {
        if (b == '1') {
            level = -level;
            cout << level << " ";
        } else cout << "0 ";
    }

    cout << "\nManchester: ";
    for (char b : data) {
        if (b == '1') cout << "L H ";
        else cout << "H L ";
    }

    cout << "Differential Manchester";
    level = -1;
    for(char a : data){
        if( a=='0' ) level = -level;
        cout << (level == 1 ?"H":"L");
        level = -level;
        cout << (level == 1 ? "H" : "L") << " | ";
    }

    cout << endl;
    return 0;
}
