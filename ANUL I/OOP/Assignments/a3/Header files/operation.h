#pragma once
#include "repository.h"

typedef void (*FunctionForUndo)(Repository*, TElem);
typedef TElem(*CopyFunction)(TElem);

typedef struct {
    TElem elem;
    FunctionForUndo fctUndo;
    DestructionFunction destr;
    CopyFunction copyFct;
} Operation;

Operation* createOperation(TElem elem, FunctionForUndo fct,
DestructionFunction destr, CopyFunction copyFct);
void destroyOperation(Operation* o);
FunctionForUndo getFunctionFromOperation(Operation* o);
CopyFunction getCopyFunctionFromOperation(Operation* o);
DestructionFunction getDestructionFunctionFromOperation(Operation* o);
TElem getElemFromOperation(Operation* o);
