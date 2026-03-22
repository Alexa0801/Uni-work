#include "User.h"
#include <fstream>
#include<vector>
#include<sstream>

istream& operator>>(istream& is, User& user)
{
    string line;
    getline(is, line);

	if (line.empty())
		return is;
	string name;
	int id;
	string idStr;
	string type;
	stringstream ss(line);
	getline(ss, name, ' ');
	getline(ss, idStr, ' ');
	getline(ss, type, ' ');
	id = stoi(idStr);

	user.setName(name);
	user.setId(id);
	user.setType(type);
	return is;
}