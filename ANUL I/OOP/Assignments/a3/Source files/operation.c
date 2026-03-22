#include "operation.h"
#include <stdlib.h>

Operation* createOperation(TElem elem, FunctionForUndo fct,
    DestructionFunction destr, CopyFunction copyFct) {
    Operation* op = malloc(sizeof(Operation));
    if (op == NULL)
        return NULL;

    op->fctUndo = fct;
    op->destr = destr;
    op->copyFct = copyFct;
    if (op->copyFct)
        op->elem = op->copyFct(elem);
    else
        op->elem = elem;

    return op;
}

void destroyOperation(Operation* o)
{
    if (o == NULL)
        return;
    if (o->copyFct && o->destr)
        o->destr(o->elem);
    free(o);
}

FunctionForUndo getFunctionFromOperation(Operation* o)
{
    if (o != NULL)
        return o->fctUndo;
    return NULL;
}

CopyFunction getCopyFunctionFromOperation(Operation* o)
{
    if (o == NULL)
        return NULL;
    return o->copyFct;
}

DestructionFunction getDestructionFunctionFromOperation(Operation* o)
{
    if (o == NULL)
        return NULL;
    return o->destr;
}

TElem getElemFromOperation(Operation* o)
{
    if (o != NULL)
        return o->elem;
    return NULL;
}
