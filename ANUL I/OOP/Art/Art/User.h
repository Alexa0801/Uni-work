#pragma once
#include <string>
#include <sstream>	
using namespace std;
class User {
private:
	string name;
	int id;
	string type;
public:
	User() {}
	User(string n, int i, string t) : name(n), id(i), type(t){}
	string getName() {
		return name;
	}
	int getId() {
		return id;
	}
	string getType() {
		return type;
	}

	void setName(const string& n) {
		name = n;
	}
	void setId(int i) {
		id = i;
	}
	void setType(const string& t) {
		type = t;
	}
	friend istream& operator>>(istream& is, User& user);
	friend ostream& operator<<(ostream& os, const User& user) {
		os << user.name << " " << to_string(user.id) << " " << user.type;
		return os;
	}


};