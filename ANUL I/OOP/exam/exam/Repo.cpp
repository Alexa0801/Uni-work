#include "Repo.h"

Repo::Repo(string rfile, string iFile)
{
	this->researcherFile = rfile;
	this->ideaFile = iFile;
	this->read();
}

void Repo::read()
{
	ifstream f(this->researcherFile);
	while (true) {
		Researcher* researcher = new Researcher();
		if (f >> *researcher)
			this->researchers.push_back(researcher);
		else
		{
			delete researcher;
			break;
		}
	}
	f.close();

	ifstream g(this->ideaFile);
	while (true) {
		Idea* idea = new Idea();
		if (g >> *idea) {
			this->ideas.push_back(idea);
		}
		else {
			delete idea;
			break;
		}
	}
	g.close();
}

void Repo::write()
{
	ofstream g(this->ideaFile);
	for (auto i : this->ideas)
	{
		g << *i << endl;
	}
	g.close();
}

void Repo::addResearcher(Researcher* r)
{
	this->researchers.push_back(r);
}

void Repo::addIdea(Idea* i)
{
	this->ideas.push_back(i);
}

vector<Researcher*> Repo::getResearchers()
{
	return this->researchers;
}

vector<Idea*> Repo::getIdeas()
{
	return this->ideas;
}

void Repo::updateIdea(Idea* oldIdea, Idea* idea)
{
	for (auto i : this->ideas) {
		if (i->getTitle() == oldIdea->getTitle())
			i = idea;
	}
}

void Repo::writeAccepted(vector<Idea*> sortedIdea)
{
	ofstream g("accepted.txt");
	for (auto i : sortedIdea)
	{
		if(i->getStatus() == "accepted")
			g << *i << endl;
	}
	g.close();
}

Repo::~Repo()
{
	for (auto r : this->researchers)
		delete r;
	for (auto i : this->ideas)
		delete i;
}





