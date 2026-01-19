#include <iostream>
#include <iomanip>
#include <string>
#include <sstream>

using namespace std;

class LogicalOperation {
public:
    virtual string getName() {
        return "LOgetName";
    }
    virtual string getSign() {
        return "LOgetSign";
    }
    virtual int estimate(int a, float b) {
        return 0x4655434B;
    }
};

class XOR : public LogicalOperation {
public:
    string getName() override {
        return "XOR";
    }
    string getSign() override {
        return "^";
    }
    int estimate(int a, float b) override {
        union {
            int int_value;
            float float_value;
        } converter;
        converter.float_value = b;
        return a ^ converter.int_value;
    }
};

class OR : public LogicalOperation {
public:
    string getName() override {
        return "OR";
    }
    string getSign() override {
        return "|";
    }
    int estimate(int a, float b) override {
        union {
            int int_value;
            float float_value;
        } converter;
        converter.float_value = b;
        return a | converter.int_value;
    }
};

class AND : public LogicalOperation {
public:
    string getName() override {
        return "AND";
    }
    string getSign() override {
        return "&";
    }
    int estimate(int a, float b) override {
        union {
            int int_value;
            float float_value;
        } converter;
        converter.float_value = b;
        return a & converter.int_value;
    }
};

class NAND : public AND {
public:
    string getName() override {
        AND temp;
        return "N" + temp.getName();
    }
    string getSign() override {
        return "~&";
    }
    int estimate(int a, float b) override {
        AND temp;
        return ~temp.estimate(a, b);
    }
};

string HEX(int in) {
    stringstream ss;
    string s = "";
    ss << hex << in;
    ss >> s;
    return s;
}

string HEX(float in) {
    stringstream ss;
    string s = "";
    union {
        int int_value;
        float float_value;
    } converter;
    converter.float_value = in;
    ss << hex << converter.int_value;
    ss >> s;
    return s;
}

int main(void) {
    cout << "Class for polymorphism :: BIT OPERATIONS\n";
    cout << "Enter an integer number:\t";
    int in;
    cin >> in;
    float fn = 1.0 * float(in);
    cout << "Input data for bit operations :: {\n"
         << "    int   :: " << in << ";\n"
         << "    float :: " << fn << ";\n"
         << "}\n";
    cout << "Hexadecimal representation :: {\n"
         << "    int   :: " << HEX(in) << ";\n"
         << "    float :: " << HEX(fn) << ";\n"
         << "}\n";
    
    int N = 4;
    LogicalOperation *Operations[N] = {new XOR(), new OR(), new AND(), new NAND()};
    
    for (int i = 0; i < N; i++) {
        cout << "Operation name :: " << Operations[i]->getName() << endl;
        cout << "Decimal format :: " << in << ' ' << Operations[i]->getSign() << ' ' << fn 
             << " = " << Operations[i]->estimate(in, fn) << endl;
        cout << "Hexadecimal format :: " << HEX(in) << ' ' << Operations[i]->getSign() 
             << ' ' << HEX(fn) << " = " << HEX(Operations[i]->estimate(in, fn)) << endl;
        cout << endl;
    }
    
    return 0;
}