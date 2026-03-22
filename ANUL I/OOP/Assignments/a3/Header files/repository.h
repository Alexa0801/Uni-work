#pragma once
#include "domain.h"
#define _CRT_SECURE_NO_WARNINGS

typedef struct
{
    int length;
    int capacity;
    Medicine* medicines;

}Repository;

Repository createRepository();
void destroyRepository(Repository* repo);

int getLength(Repository* repo);
void addMedicine(Repository* repo, Medicine med);
void removeMedicine(Repository* repo, Medicine med);
void resize(int* capacity, int length, Medicine** medicines);

void updateMedicineQuantity(Repository* repo, Medicine med, int new_quantity);
void updateMedicinePrice(Repository* repo, Medicine med, float new_price);
void updateMedicineName(Repository* repo, Medicine med, char new_name[]);
void updateMedicineConcentration(Repository* repo, Medicine med, double new_concentration);

int searchMedicine(Repository* repo, Medicine med);
void printAll(Repository* repo, Medicine** medicines, int* length);
void findMedicinesWithString(Repository* repo, char name[], Medicine** found_medicines, int* length);
void sortMedicinesAlphabetically(Medicine** medicines, int* length);
void filterMedicines(Repository* repo, Medicine** found_medicines, int* length, char name[]);
void sortByQuantity(Medicine** medicines, int* length);
void filterByQuantity(Repository* repo, Medicine** found_medicines, int* length);
void filterMedicinesByNameDescendingByConcentartion(Repository* repo, Medicine** found_medicines, int* length, char name[]);
void sortMedicinesByConcentration(Medicine** medicines, int* length);

void shortInSupply(Repository* repo, Medicine** found_medicines, int* length, int x);