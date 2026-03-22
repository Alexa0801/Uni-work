#pragma once
#include "Repo.h"

class Service {
private:
	Repo* repo;
public:
	Service(string docFile, string patFile) {
		this->repo = new Repo(docFile, patFile);
	}
	~Service() {
		delete this->repo;
	}

	vector<Doctor*> getDoctors(){
		return this->repo->getDoctors();
	}

	vector<Patient*> getPatients() {
		return this->repo->getPatients();
	}

	vector<Patient*> getAscendingByDate() {
		vector<Patient*> result = getPatients();
		std::sort(result.begin(), result.end(), [](Patient* a, Patient *b) {
			return a->getDate() < b->getDate();
			});
		return result;
	}
	vector<Patient*> getPatientsForDoctor(string doctorName) {
		vector<Patient*> allPatients = getPatients();
		vector<Patient*> filtered;
		for (auto p : allPatients) {
			if (p->getDoctor() == doctorName) {
				filtered.push_back(p);
			}
		}
		return filtered;
	}

};