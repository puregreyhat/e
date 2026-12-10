#include<iostream>
#include<string>
using namespace std;

int main(){
    string data;
    cin >> data;

    cout << "UniPolar NRZ\n";
    for(char a : data){
        cout << (a=='1' ? "+1" : "0");
    }
    cout <<"Polar NRZ-L";
        for ( char a: data){
                cout << (a == '1' ? "+1" : "-1");
        }

        cout << "NRZI";
        int level = -1;
        for(char a : data){
            if(a=='1') level = -level;
            cout << level;
        }

        cout << "Bipolar AMI";
        level = -1;
        for( char a : data){
            if(a == '1'){
            level = -level;
            cout << level;
        }
            else{
                cout << "0";
            }
        }

        cout << "\n Manchester";
        for(char a : data){
            if(a=='1'){
                cout << "L H";
            }else{
                cout << "H L";
            }
        }

        cout << "\n Differential Manchester";
        level = -1;
        for(char a : data){
            if(a=='0') {level = -level;};
            cout << (level == 1 ? "H" : "L");
            level = -level;
            cout << (level == 1 ? "H" : "L") << " | ";
        }

}