#include "AdministratorService.h"

AdministratorService::AdministratorService(const Repository& repo)
    : repository(repo) {
}

bool AdministratorService::addTrenchCoat(const TrenchCoat& trenchCoat) {
    return repository.addTrenchCoat(trenchCoat);
}

bool AdministratorService::removeTrenchCoat(int index) {
    return repository.removeTrenchCoat(index);
}

bool AdministratorService::updateTrenchCoat(int index, const TrenchCoat& updatedTrenchCoat) {
    return repository.updateTrenchCoat(index, updatedTrenchCoat);
}

std::vector<TrenchCoat> AdministratorService::getAllTrenchCoats() const {
    return repository.getAllTrenchCoats();
}
