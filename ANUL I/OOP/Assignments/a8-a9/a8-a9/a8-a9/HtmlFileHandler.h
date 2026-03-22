#pragma once
#include "FileHandler.h"
#include <fstream>

class HtmlFileHandler : public FileHandler {
public:
    void saveToFile(const std::vector<TrenchCoat>& basket, const std::string& fileName) const override {
        std::ofstream outFile(fileName);
        outFile << "<!DOCTYPE html>\n<html>\n<head>\n<title>Shopping Basket</title>\n</head>\n<body>\n";
        outFile << "<table border=\"1\">\n<tr><th>Size</th><th>Color</th><th>Price</th><th>Quantity</th><th>Photograph</th></tr>\n";
        for (const auto& coat : basket) {
            outFile << "<tr><td>" << coat.getSize() << "</td>"
                << "<td>" << coat.getColor() << "</td>"
                << "<td>" << coat.getPrice() << "</td>"
                << "<td>" << coat.getQuantity() << "</td>"
                << "<td><a href=\"" << coat.getPhotograph() << "\">Link</a></td></tr>\n";
        }
        outFile << "</table>\n</body>\n</html>";
        outFile.close();
    }
};
