#include "service.h"
#include <stdlib.h>

Service createService(Repository* repository)
{
	Service service;
	service.repository = repository;

	return service;
}

void serviceAddMedicine(Service* service, char name[100], double concentration, int quantity, float price)
{
	addMedicine(service->repository, createMedicine(name, concentration, quantity, price));
}

void serviceGetLength(Service* service)
{
	return getLength(service->repository);
}

void serviceRemoveMedicine(Service* service, char name[100], double concentration, int quantity)
{
	removeMedicine(service->repository, createMedicine(name, concentration, quantity, 0));
}

void serviceUpdateMedicineQuantity(Service* service, char name[100], double concentration, int new_quantity)
{
	updateMedicineQuantity(service->repository, createMedicine(name, concentration, 0, 0), new_quantity);
}

void serviceUpdateMedicinePrice(Service* service, char name[100], double concentration, float new_price)
{
	updateMedicinePrice(service->repository, createMedicine(name, concentration, 0, 0), new_price);
}

void serviceUpdateMedicineName(Service* service, char name[100], double concentration, char new_name[100])
{
	updateMedicineName(service->repository, createMedicine(name, concentration, 0, 0), new_name);
}

void serviceUpdateMedicineConcentration(Service* service, char name[100], double concentration, double new_concentration)
{
	updateMedicineConcentration(service->repository, createMedicine(name, concentration, 0, 0), new_concentration);
}

void servicePrintAll(Service* service, Medicine** medicines, int* length)
{
	printAll(service->repository, medicines, length);
}

void serviceFilterMedicines(Service* service, Medicine** found_medicines, int* length, char name[])
{
	filterMedicines(service->repository, found_medicines, length, name);
}

void serviceFilterByQuantity(Service* service, Medicine** found_medicines, int* length)
{
	filterByQuantity(service->repository, found_medicines, length);
}

void serviceFilterMedicinesByNameDescendingByConcentration(Service* service, Medicine** found_medicines, int* length, char name[]) {
	filterMedicinesByNameDescendingByConcentartion(service->repository, found_medicines, length, name);
}

void serviceShortInSupply(Service* service, Medicine** found_medicines, int* length, int x)
{
	shortInSupply(service->repository, found_medicines, length, x);
}