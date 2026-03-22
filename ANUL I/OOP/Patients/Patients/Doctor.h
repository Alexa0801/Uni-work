#pragma once

#include<string>
#include<fstream>
#include<sstream>
using namespace std;

class Doctor {
private:
	string name;
	string specialisation;

public:
	Doctor() {}
	Doctor(string name, string specialisation) :name(name), specialisation(specialisation) {}
	string getName() {
		return name;
	}
	string getSpecialisation() {
		return specialisation;
	}
	void setName(string newName) {
		name = newName;
	}
	void setSpecialisation(string newSpec) {
		specialisation = newSpec;
	}
	friend istream& operator>>(istream& is, Doctor& doc);
};