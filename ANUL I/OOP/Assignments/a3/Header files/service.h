#pragma once
#include "repository.h"

typedef struct
{
    Repository* repository;
}Service;

Service createService(Repository* repository);

void serviceAddMedicine(Service* service, char name[100], double concentration, int quantity, float price);
void serviceGetLength(Service* service);
void serviceRemoveMedicine(Service* service, char name[100], double concentration, int quantity);

void serviceUpdateMedicineQuantity(Service* service, char name[100], double concentration, int new_quantity);
void serviceUpdateMedicinePrice(Service* service, char name[100], double concentration, float new_price);
void serviceUpdateMedicineName(Service* service, char name[100], double concentration, char new_name[100]);
void serviceUpdateMedicineConcentration(Service* service, char name[100], double concentration, double new_concentration);

void servicePrintAll(Service* service, Medicine** medicines, int* length);
void serviceFilterMedicines(Service* service, Medicine** found_medicines, int* length, char name[]);
void serviceFilterByQuantity(Service* service, Medicine** found_medicines, int* length);
void serviceFilterMedicinesByNameDescendingByConcentration(Service* service, Medicine** found_medicines, int* len, char name[]);
void serviceShortInSupply(Service* service, Medicine** found_medicines, int* length, int x);
