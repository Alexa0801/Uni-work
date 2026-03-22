#include "Item.h"
#include <fstream>
#include <vector>
#include <sstream>
using namespace std;
istream& operator>>(istream& is, Item& item)
{
	string line;
	getline(is, line);
	if (line.empty())
		return is;
	string name;
	string category;
	string offeredPrice;
	string offerStr;
	string offersStr;
	stringstream ss(line);
	getline(ss, name, ' ');
	getline(ss, category, ' ');
	getline(ss, offeredPrice, ' ');
	getline(ss, offersStr, ' ');

	stringstream offersStream(offersStr);
	vector<Offer> offers;
	while (getline(offersStream, offerStr, ',')) {
		stringstream offerStream(offerStr);
		Offer offer;
		string userIdStr, date, offeredPriceStr;
		getline(offerStream, userIdStr, ':');
		getline(offerStream, date, ':');
		getline(offerStream, offeredPriceStr, ':');
		offer.userId = stoi(userIdStr);
		offer.date = date;
		offer.offeredPrice = stoi(offeredPriceStr);
		offers.push_back(offer);
	}
	item.setName(name);
	item.setCategory(category);
	item.setPrice(stoi(offeredPrice));
	item.setOffers(offers);
	return is;
}
