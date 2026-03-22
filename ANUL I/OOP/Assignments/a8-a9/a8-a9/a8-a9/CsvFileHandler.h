#pragma once
#include "FileHandler.h"
#include <fstream>

class CsvFileHandler : public FileHandler {
public:
    void saveToFile(const std::vector<TrenchCoat>& basket, const std::string& fileName) const override {
        std::ofstream outFile(fileName);
        for (const auto& coat : basket) {
            outFile << coat.getSize() << ","
                << coat.getColor() << ","
                << coat.getPrice() << ","
                << coat.getQuantity() << ","
                << coat.getPhotograph() << "\n";
        }
        outFile.close();
    }
};
