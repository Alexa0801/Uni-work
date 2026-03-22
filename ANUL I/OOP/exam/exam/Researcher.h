#pragma once
#include <string>
#include <sstream>

using namespace std;

class Researcher {
private:
	string name;
	string position;
public:
	Researcher() {};
	Researcher(string name, string position) :name(name), position(position) {}

	string getName();
	string getPosition();

	void setName(string newName);
	void setPosition(string newPosition);

	friend istream& operator>>(istream& is, Researcher& r);
};