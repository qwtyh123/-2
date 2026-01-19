#include <iostream>
#include <iomanip>
#include <ctime>
#include <cstdlib>

using namespace std;

#define jump goto

struct MyException {
    int code;
    MyException(int e) {
        this->code = e;
    }
};

template<typename T> class MyVector
{
private:
    int currentIndex;
    int currentSize;
    T* dataArray;
    friend class Iterator;
public:
    MyVector() {
        dataArray = new T[10];
        currentSize = 10;
        currentIndex = 0;
    }
    MyVector(size_t initialSize) {
        dataArray = new T[initialSize];
        currentSize = initialSize;
        currentIndex = 0;
    }
    ~MyVector() {
        delete[] dataArray;
    }
    MyVector(MyVector& otherVector) {
        currentSize = otherVector.currentSize;
        dataArray = new T[currentSize];
        for (int i = 0; i < currentSize; i++) {
            dataArray[i] = otherVector.dataArray[i];
        }
        currentIndex = otherVector.currentIndex;
    }
    MyVector& operator= (const MyVector& otherVector) {
        if (this != &otherVector) {
            delete[] dataArray;
            currentSize = otherVector.currentSize;
            currentIndex = otherVector.currentIndex;
            dataArray = new T[currentSize];
            for (int i = 0; i < currentSize; i++) {
                dataArray[i] = otherVector.dataArray[i];
            }
        }
        return *this;
    }
    void PushBack(T& obj) {
        if (currentSize == currentIndex) {
            T* temp = new T[currentSize + 10];
            for (int i = 0; i < currentSize; i++)
                temp[i] = dataArray[i];
            currentSize += 10;
            delete[] dataArray;
            dataArray = temp;
        }
        dataArray[currentIndex] = obj;
        currentIndex++;
    }
    void PopBack() {
        if (currentIndex > 0) {
            currentIndex--;
        }
    }
    void Remove(int numElements) {
        if (numElements > currentIndex)
            throw MyException(1);
        currentIndex -= numElements;
    }
    T& operator[] (int index) {
        if (index < 0 || index >= currentIndex)
            throw MyException(2);
        return dataArray[index];
    }
    T& at(int index) {
        if (index < 0 || index >= currentIndex)
            throw MyException(2);
        return dataArray[index];
    }
    unsigned int size() {
        return currentIndex;
    }
    bool IsEmpty() {
        return currentIndex == 0;
    }
    class Iterator {
    private:
        friend class MyVector;
        T* currentPtr;
    public:
        T& operator* () {
            return *currentPtr;
        }
        bool operator!= (Iterator& other) {
            return currentPtr != other.currentPtr;
        }
        Iterator operator++ (int) {
            Iterator temp = *this;
            currentPtr++;
            return temp;
        }
        Iterator& operator++ () {
            currentPtr++;
            return *this;
        }
    };
    Iterator begin() {
        Iterator it;
        it.currentPtr = dataArray;
        return it;
    }
    Iterator end() {
        Iterator it;
        it.currentPtr = dataArray + currentIndex;
        return it;
    }
};

int main(void) {
    srand(time(0));
    int size;
    cout << "Enter size of Vector: ";
    cin >> size;
    cout << endl;
    
    MyVector<int> Vec(size);
    for(int i = 0; i < size; i++) {
        int randomValue = rand() % 0x7FFFFFFF - 0x80000000;
        Vec.PushBack(randomValue);
    }
    
    cout << "Contents of Randomized Vector :: {\n"; 
    for (int i = 0; i < size; i++) {
        cout << "\t" << hex << Vec[i] << "\tat index:\t" << dec << i << endl;
    }
    cout << "}" << endl;
    
    input_index:
    cout << "Enter index to check value: ";
    int indexToCheck;
    cin >> indexToCheck;
    
    try {
        cout << "At index " << indexToCheck << " is stored: ";
        int value = Vec[indexToCheck];
        cout << hex << value << endl << "Enter Again (To exit :: Ctrl + C)\n";
        jump input_index;
    } catch (MyException e) {
        switch (e.code)
        {
        case 2:
            cout << endl << "Index " << indexToCheck << " is OUT OF BOUNDS!\n Re-Enter index to check!\n";
            jump input_index;
            break;
        default:
            cout << "Another error occurred :: Exiting Program!\n";
            jump exit_program;
            break;
        } 
    }
    
    exit_program:
    return 0;
}