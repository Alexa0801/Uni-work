#include "Doctor.h"

istream& operator>>(istream& is, Doctor& doc)
{
	string line;
	getline(is, line);

	if (line.empty())
		return is;
	string name;
	string spec;
	stringstream ss(line);
	getline(ss, name, ' ');
	getline(ss, spec, ' ');

	doc.setName(name);
	doc.setSpecialisation(spec);
	return is;
}
