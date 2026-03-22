#pragma once
#include <vector>
#include "Researcher.h"
#include "Idea.h"

using namespace std;

class Repo {
private:
	vector<Researcher*> researchers;
	vector<Idea*> ideas;
	string researcherFile;
	string ideaFile;
public:
	Repo(string rfile, string iFile);

	void read();
	void write();

	void addResearcher(Researcher* r);
	void addIdea(Idea* i);
	vector<Researcher*> getResearchers();
	vector<Idea*> getIdeas();
	void updateIdea(Idea* oldIdea, Idea* idea);

	void writeAccepted(vector<Idea*> sortedIdea);
	~Repo();
};