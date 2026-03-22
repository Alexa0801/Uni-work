#pragma once
#include "Doctor.h"
#include "Patient.h"
#include <vector>

using namespace std;

class Repo {
private:
	vector<Doctor*> doctors;
	vector<Patient*> patients;
	string doctorFile, patientFile;
public:
	Repo(string dFile, string pFile);
	~Repo();
	vector<Doctor*> getDoctors();
	vector<Patient*> getPatients();

	void read();
	void write();

	void addPatient(Patient* patient);
};