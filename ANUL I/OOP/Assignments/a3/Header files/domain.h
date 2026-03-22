#pragma once
#define _CRT_SECURE_NO_WARNINGS

//Medicine with the following attributes: `name`, `concentration`, `quantity`, `price`
typedef struct {
    char name[100];
    double concentration;
    int quantity;
    float price;
} Medicine;

Medicine createMedicine(char name[], double concentration, int quantity, float price);

void getName(Medicine m, char name[]);
double getConcentration(Medicine m);
int getQuantity(Medicine m);
float getPrice(Medicine m);