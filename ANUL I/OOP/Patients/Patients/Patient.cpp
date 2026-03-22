#include "Patient.h"

istream& operator>>(istream& is, Patient& pat)
{
	string line;
	getline(is, line);
	if (line.empty())
		return is;
	string name;
	string diagnosis;
	string specialisation;
	string doctor;
	string date;
	stringstream ss(line);
	getline(ss, name, ' ');
	getline(ss, diagnosis, ' ');
	getline(ss, specialisation, ' ');
	getline(ss, doctor, ' ');
	getline(ss, date, ' ');

	pat.setName(name);
	pat.setDiagnosis(diagnosis);
	pat.setSpecialisation(specialisation);
	pat.setDoctor(doctor);
	pat.setDate(date);
	return is;
}


