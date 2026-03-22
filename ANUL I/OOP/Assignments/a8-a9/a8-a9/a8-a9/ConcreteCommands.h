#pragma once
#include "UndoRedoCommand.h"
#include "Repository.h"
#include "Coat.h"

class AddCommand : public UndoRedoCommand {
    Repository& repo;
    TrenchCoat coat;
public:
    AddCommand(Repository& r, const TrenchCoat& c) : repo(r), coat(c) {}
    void undo() override { repo.removeTrenchCoat(repo.getTrenchCoatPosition(coat)); }
    void redo() override { repo.addTrenchCoat(coat); }
};

class RemoveCommand : public UndoRedoCommand {
    Repository& repo;
    TrenchCoat coat;
    int index;
public:
    RemoveCommand(Repository& r, const TrenchCoat& c, int idx) : repo(r), coat(c), index(idx) {}
    void undo() override { repo.addTrenchCoat(coat); }
    void redo() override { repo.removeTrenchCoat(index); }
};

class UpdateCommand : public UndoRedoCommand {
    Repository& repo;
    TrenchCoat oldCoat, newCoat;
    int index;
public:
    UpdateCommand(Repository& r, int idx, const TrenchCoat& oldC, const TrenchCoat& newC)
        : repo(r), oldCoat(oldC), newCoat(newC), index(idx) {
    }
    void undo() override { repo.updateTrenchCoat(index, oldCoat); }
    void redo() override { repo.updateTrenchCoat(index, newCoat); }
};
