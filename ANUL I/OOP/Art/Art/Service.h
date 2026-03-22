#pragma once
#include "Repo.h"
#include "Obs.h"

class Service {

private:
	Repo* repo;
	vector<Obs*> observers;
public:
	Service(string userFile, string itemFile) {
		this->repo = new Repo(userFile, itemFile);
	}
	~Service() {
		delete this->repo;
	}
	vector<User*> getUsers() {
		return this->repo->getUsers();
	}
	vector<Item*> getItems() {
		return this->repo->getItems();
	}
	vector<Item*> getSortedItems() {
		vector<Item*> items = this->repo->getItems();
		sort(items.begin(), items.end(), [](Item* a, Item* b) {
			return a->getPrice() < b->getPrice();
			});
		return items;
	}
	vector<string> getCategories() {
		vector<Item*> items = this->repo->getItems();
		set<string> categoriesSet;
		for (auto item : items) {
			categoriesSet.insert(item->getCategory());
		}
		vector<string> categories(categoriesSet.begin(), categoriesSet.end());
		return categories;
	}
	vector<Item*> getItemsByCategory(const string& category) {
		vector<Item*> items = this->repo->getItems();
		vector<Item*> filteredItems;
		for (auto item : items) {
			if (item->getCategory() == category) {
				filteredItems.push_back(item);
			}
		}
		return filteredItems;
	}
	void addItem(Item* item) {
		this->repo->addItem(item);
		this->repo->write();
		notifyObservers();
	}
	void updateItem(Item* item) {
		this->repo->write();
		notifyObservers();
	}
	void addObserver(Obs* obs) {
		observers.push_back(obs);
	}
	void removeObserver(Obs* obs) {
		observers.erase(remove(observers.begin(), observers.end(), obs), observers.end());
	}
protected:
	void notifyObservers() {
		for (auto obs : observers) {
			obs->update();
		}
	}
};