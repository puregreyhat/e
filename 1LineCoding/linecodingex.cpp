#include<iostream>
#include<string>
using namespace std;

int main(){
    string data;
    cin >> data;

    cout << "UniPolar NRZ\n";
    for(char a : data){
        cout << (a=='1' ? "+1" : "0")
    }
}