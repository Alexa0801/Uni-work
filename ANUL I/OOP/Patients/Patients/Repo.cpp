#include "Repo.h"

Repo::Repo(string dFile, string pFile)
{
	this->doctorFile = dFile;
	this->patientFile = pFile;
	this->read();
}

Repo::~Repo()
{
	for (auto d : this->doctors)
		delete d;
	for (auto p : this->patients)
		delete p;
}

vector<Doctor*> Repo::getDoctors()
{
	return this->doctors;
}

vector<Patient*> Repo::getPatients() {
	return this->patients;
}

void Repo::read()
{
	ifstream f(this->doctorFile);
	while (true) {
		Doctor* doc= new Doctor();
		if (f >> *doc)
			this->doctors.push_back(doc);
		else
		{
			delete doc;
			break;
		}
	}
	f.close();

	ifstream g(this->patientFile);
	while (true) {
		Patient* pat = new Patient();
		if (g >> *pat) {
			this->patients.push_back(pat);
		}
		else
		{
			delete pat;
			break;
		}
	}
	g.close();
}

void Repo::write() {
	ofstream g(this->patientFile);
	for (auto i : this->patients)
	{
		g << *i << endl;
	}
	g.close();
}

void Repo::addPatient(Patient* patient)
{
	this->patients.push_back(patient);
}
