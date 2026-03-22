#include "Service.h"
#include<algorithm>
Service::Service(string rFile, string iFile)
{
	repo = new Repo(rFile, iFile);
}

vector<Researcher*> Service::getResearchers()
{
	return this->repo->getResearchers();
}

vector<Idea*> Service::getIdeas()
{
	return this->repo->getIdeas();
}

vector<Idea*> Service::getSortedByDuration()
{
	vector<Idea*> sortedIdeas = this->getIdeas();
	sort(sortedIdeas.begin(), sortedIdeas.end(), [](Idea* a, Idea* b) {return a->getDuration() < b->getDuration(); });
	return sortedIdeas;
}

void Service::addIdea(Idea* i)
{
	this->repo->addIdea(i);
	this->repo->write();
}

void Service::updateIdea(Idea* oldIdea, Idea* newIdea)
{
	this->repo->updateIdea(oldIdea, newIdea);
	this->repo->write();
}

void Service::saveAll()
{
	this->repo->writeAccepted(this->getSortedByDuration());
}

