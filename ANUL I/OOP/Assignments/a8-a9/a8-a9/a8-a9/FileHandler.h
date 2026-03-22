#pragma once
#include <vector>
#include "Coat.h"

class FileHandler {
public:
    virtual ~FileHandler() = default;

    // Virtual method to save the shopping basket
    virtual void saveToFile(const std::vector<TrenchCoat>& basket, const std::string& fileName) const = 0;
};
