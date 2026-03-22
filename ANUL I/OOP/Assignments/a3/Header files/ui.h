#pragma once
#define _CRT_SECURE_NO_WARNINGS
#include <stdio.h>
#include <stdbool.h>
#include "service.h"

void uiAddMedicine(Service* service);
void uiRemoveMedicine(Service* service);
void uiUpdateMedicineQuantity(Service* service);
void uiUpdateMedicinePrice(Service* service);
void uiUpdateMedicineName(Service* service);
void uiUpdateMedicineConcentration(Service* service);
void uiPrintAll(Service* service);
void uiFilterMedicines(Service* service);
void uiFilterByQuantity(Service* service);
void uiShortSupply(Service* service);
void uiFilterByNameDescendingByConcentration(Service* service);
void printMenu();
void add10Medicines(Service* service);
void ui(Repository* repo, Service* service);