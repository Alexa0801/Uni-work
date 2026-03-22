#include "domain.h"
#include <string.h>

//create medicine
Medicine createMedicine(char name[], double concentration, int quantity, float price)
{
    Medicine m;
    strcpy(m.name, name);
    m.concentration = concentration;
    m.quantity = quantity;
    m.price = price;
    return m;
}

void getName(Medicine m, char name[])
{
    strcpy(name, m.name);
}

double getConcentration(Medicine m)
{
    return m.concentration;
}

int getQuantity(Medicine m)
{
    return m.quantity;
}

float getPrice(Medicine m)
{
    return m.price;
}