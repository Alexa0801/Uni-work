#pragma once
#include <vector> 
#include <string> 
#include "Coat.h" 

class Repository {
private:
    std::vector<TrenchCoat> allTrenchCoats;
    std::string fileName;

    // Load data from file
    void loadFromFile();

    // Save data to file
    void saveToFile() const;

public:
    // Default constructor
    Repository() : fileName("") {}

    // Constructor with file name
    Repository(const std::string& fileName);

    // Returns all trench coats in the repository
    std::vector<TrenchCoat> getAllTrenchCoats() const;

    // Adds a trench coat to the internal vector. Returns true if successful, false if the coat already exists
    bool addTrenchCoat(TrenchCoat coatToAdd);

    // Removes a trench coat by index. Returns true if successful, false if the index is invalid
    bool removeTrenchCoat(int indexOfTrenchCoatToRemove);

    // Finds the position of a trench coat in the repository. Returns the index if found, -1 otherwise.
    int getTrenchCoatPosition(const TrenchCoat& trenchCoat) const;


    // Updates a trench coat at a given index. Returns true if successful, false if the index is invalid
    bool updateTrenchCoat(int indexOfTrenchCoatToUpdate, TrenchCoat updatedTrenchCoat);
};
