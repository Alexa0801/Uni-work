#pragma once
#include <string>
#include <sstream>
using namespace std;
class Bill
{
public: 
	string name;
	string serialNumber;
	double price;
	string isPaid;
public:
	Bill() : name(""), serialNumber(""), price(0.0), isPaid("") {}
	Bill(const string& name, const string& serialNumber, double price, string isPaid)
		: name(name), serialNumber(serialNumber), price(price), isPaid(isPaid) {
	}
	string getName() const { return name; }
	string getSerialNumber() const { return serialNumber; }
	double getPrice() const { return price; }
	string getIsPaid() const { return isPaid; }


};
std::istream& operator>>(std::istream& is, Bill& bill);
