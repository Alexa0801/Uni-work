#pragma once
#include "Repo.h"

class Service {
private:
	Repo* repo;
	
public:
	Service(string rFile, string iFile);
	vector<Researcher*> getResearchers();
	vector<Idea*> getIdeas();

	vector<Idea*> getSortedByDuration();

	void addIdea(Idea* i);
	void updateIdea(Idea* oldIdea, Idea* newIdea);

	void saveAll();
};