#include <iostream>
#include <fstream>
#include <string>

int main() {
    std::ifstream in("students.csv");
    if (!in) {
        std::cout << "No data found.\n";
        return 0;
    }

    std::string id;
    int marks, count = 0;
    double total = 0;

    while (in >> id) {
        if (in.peek() == ',') in.ignore();
        in >> marks;
        total += marks;
        count++;
    }

    if (count > 0)
        std::cout << "Average GPA: " << (total / count) / 25 << std::endl;
    else
        std::cout << "No records.\n";

    return 0;
}
