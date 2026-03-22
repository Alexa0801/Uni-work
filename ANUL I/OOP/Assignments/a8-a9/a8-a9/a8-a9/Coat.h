#pragma once
#include <string>
#include <iostream>

class TrenchCoat {
private:
    int size;
    std::string color;
    double price;
    int quantity;
    std::string photograph;

public:
    // Default constructor
    TrenchCoat() : size(0), color(""), price(0.0), quantity(0), photograph("") {}

    // Constructor
    TrenchCoat(int size, const std::string& color, double price, int quantity, const std::string& photograph);

    // Getters
    int getSize() const;
    std::string getColor() const;
    double getPrice() const;
    int getQuantity() const;
    std::string getPhotograph() const;

    // Setters
    void setSize(int size);
    void setColor(const std::string& color);
    void setPrice(double price);
    void setQuantity(int quantity);
    void setPhotograph(const std::string& photograph);

    // Other methods
    std::string toString() const;

    // Overload insertion operator for output
    friend std::ostream& operator<<(std::ostream& os, const TrenchCoat& coat);

    // Overload extraction operator for input
    friend std::istream& operator>>(std::istream& is, TrenchCoat& coat);
};
