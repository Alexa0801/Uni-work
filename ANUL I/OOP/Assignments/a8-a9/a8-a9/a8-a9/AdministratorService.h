#pragma once
#include "Repository.h"
#include <vector>

class AdministratorService {
private:
    Repository repository;

public:
    AdministratorService(const Repository& repo);

    bool addTrenchCoat(const TrenchCoat& trenchCoat);
    bool removeTrenchCoat(int index);
    bool updateTrenchCoat(int index, const TrenchCoat& updatedTrenchCoat);
    std::vector<TrenchCoat> getAllTrenchCoats() const;
};