#pragma once
#include <string>
#include <fstream>
#include <sstream>

using namespace std;

class Patient {
private:
	string name;
	string diagnosis;
	string specialisation;
	string doctor;
	string date;
public:
	Patient() {}
	Patient(string n, string diag, string spec, string doc, string date) :name(n), diagnosis(diag), specialisation(spec), doctor(doc), date(date) {}
	
	string getName() {
		return name;
	}
	string getDiagnosis() {
		return diagnosis;
	}
	string getSpecialisation() {
		return specialisation;
	}
	string getDoctor() {
		return doctor;
	}
	string getDate() {
		return date;
	}

	void setName(string newName) {
		name = newName;
	}
	void setDiagnosis(string newDiag) {
		diagnosis = newDiag;
	}
	void setSpecialisation(string newSpec) {
		specialisation = newSpec;
	}
	void setDoctor(string newDoc) {
		doctor = newDoc;
	}
	void setDate(string newDate) {
		date = newDate;
	}
	friend istream& operator>>(istream& is, Patient& pat);
	friend ostream& operator<<(ostream& os, const Patient& pat) {
		os << pat.name << " " << pat.diagnosis << " " << pat.specialisation << " " << pat.doctor << " " << pat.date << " ";
		return os;
		
	}
};