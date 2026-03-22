#pragma once
#include "FileHandler.h"

class UserService {
private:
    std::vector<TrenchCoat> shoppingBasket;
    double totalSum;

public:
    UserService() : totalSum(0.0) {}

    void addToBasket(const TrenchCoat& coat);
    std::vector<TrenchCoat> getBasket() const;
    double getTotalSum() const;

    // Save the shopping basket using a FileHandler
    void saveBasketToFile(const FileHandler& fileHandler, const std::string& fileName) const {
        fileHandler.saveToFile(shoppingBasket, fileName);
    }
};