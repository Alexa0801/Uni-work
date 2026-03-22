#include "Repository.h"

void Repository::loadFromFile() {
    std::ifstream inFile("bills.txt");
    if (!inFile.is_open()) {
        throw std::runtime_error("Could not open file");
    }

    Bill bill;
    while (inFile >> bill) {
        bills.push_back(bill);
    }
    inFile.close();
}

Repository::Repository()
{
	loadFromFile();
}

std::vector<Bill> Repository::getAll() const {
	return bills;
}

std::istream& operator>>(std::istream& is, Bill& bill) {
	std::string line;
	if (std::getline(is, line)) {
		std::istringstream iss(line);
		std::string token;


		std::getline(iss, bill.name, ';');

		std::getline(iss, bill.serialNumber, ';');

		std::getline(iss, token, ';');
		bill.price = std::stod(token);

		std::getline(iss, bill.isPaid, ';');
	}
	return is;
}