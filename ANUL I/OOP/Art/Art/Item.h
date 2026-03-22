#pragma once
#include <string>
#include <vector>
#include<iostream>

using namespace std;

struct Offer {
	int userId;
	string date;
	int offeredPrice;
};

class Item {
private:
	string name;
	string category;
	int price;
	vector<Offer> offers;
public:
	Item() {}
	Item(string n, string c, int p, vector<Offer> o = {}) : name(n), category(c), price(p), offers(o) {}
	string getName() {
		return name;
	}
	string getCategory() {
		return category;
	}
	vector<Offer> getOffers() {
		return offers;
	}
	int getPrice() {
		return price;
	}
	void setPrice(int p) {
		price = p;
	}
	void setName(const string& n) {
		name = n;
	}
	void setCategory(const string& c) {
		category = c;
	}
	void setOffers(const vector<Offer>& o) {
		offers = o;
	}
	friend istream& operator>>(istream& is, Item& item);
	friend ostream& operator<<(ostream& os, const Item& item) {
		os << item.name << " " << item.category << " " << item.price << " ";
		for (const auto& offer : item.offers) {
			os << offer.userId << ":" << offer.date << ":" << offer.offeredPrice << ",";
		}
		return os;
	}
};