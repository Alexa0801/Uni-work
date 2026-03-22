#include "repository.h"
#include <stdlib.h>
#include <stdbool.h>

//create new repo
Repository createRepository()
{
	Repository repo;
	repo.capacity = 2;
	repo.length = 0;
	repo.medicines = (Medicine*)malloc(repo.capacity * sizeof(Medicine));

	return repo;
}

//destroy repo
void destroyRepository(Repository* repo)
{
	free(repo->medicines);
}

int getLength(Repository* repo)
{
	return repo->length;
}

//function that adds a medicine to the repository
//if the medicine already exists, we only update the quantity
//and if the medicine already exists with a different price, we print a message
void addMedicine(Repository* repo, Medicine med)
{
	int found = 0;
	for (int i = 0; i < repo->length; i++)
	{
		if (strcmp(repo->medicines[i].name, med.name) == 0 && repo->medicines[i].concentration == med.concentration)
		{
			if (repo->medicines[i].price != med.price)
			{
				printf("Medicine already exists with a different price!\n");
				return -1;
			}
			repo->medicines[i].quantity += med.quantity;
			found = 1;
		}
	}
	if (found == 0)
	{
		if (repo->length == repo->capacity)
			resize(&repo->capacity, repo->length,&repo->medicines);
		repo->medicines[repo->length] = med;
		repo->length++;
	}
}

void resize(int* capacity,int length, Medicine** medicines)
{
	*capacity *= 2;
	Medicine* aux = (Medicine*)malloc(*capacity * sizeof(Medicine));
	for (int j = 0; j < length; j++)
		aux[j] = (*medicines)[j];
	free(*medicines);
	*medicines = aux;
}

//function that removes a medicine from the repository
void removeMedicine(Repository* repo, Medicine med)
{
	int i = searchMedicine(repo, med);
	if (i != -1)
	{
		if (repo->medicines[i].quantity < med.quantity)
		{
			printf("Not enough in stock!\n");
			return -1;
		}
		repo->medicines[i].quantity -= med.quantity;
		if (repo->medicines[i].quantity == 0)
		{
			for (int j = i; j < repo->length - 1; j++)
			{
				repo->medicines[j] = repo->medicines[j + 1];
			}
			repo->length--;
		}

	}
	else return -1;
}

//function that updates the quantity of a medicine
void updateMedicineQuantity(Repository* repo, Medicine med, int new_quantity)
{
	if (searchMedicine(repo, med) != -1)
		repo->medicines[searchMedicine(repo, med)].quantity = new_quantity;
	else return -1;
}

//function that updates the price of a medicine
void updateMedicinePrice(Repository* repo, Medicine med, float new_price)
{
	if (searchMedicine(repo, med) != -1)
		repo->medicines[searchMedicine(repo, med)].price = new_price;
	else return -1;
}

//function that updates the name of a medicine
void updateMedicineName(Repository* repo, Medicine med, char new_name[])
{
	if (searchMedicine(repo, med) != -1)
		strcpy(repo->medicines[searchMedicine(repo, med)].name, new_name);
	else return -1;
}

//function that updates the concentration of a medicine
void updateMedicineConcentration(Repository* repo, Medicine med, double new_concentration)
{
	if (searchMedicine(repo, med) != -1)
		repo->medicines[searchMedicine(repo, med)].concentration = new_concentration;
	else return -1;
}

int searchMedicine(Repository* repo, Medicine med)
{
	for (int i = 0; i < repo->length; i++)
	{
		if (strcmp(repo->medicines[i].name, med.name) == 0 && repo->medicines[i].concentration == med.concentration)
		{
			return i;
		}
	}
	return -1;
}

void printAll(Repository* repo, Medicine** medicines, int* length)
{
	*medicines = (Medicine*)malloc(repo->length * sizeof(Medicine));
	for (int i = 0; i < repo->length; i++)
	{
		(*medicines)[i] = repo->medicines[i];
		(*length)++;
	}
}

void findMedicinesWithString(Repository* repo, char name[], Medicine** found_medicines, int* length)
{
	*length = 0;
	int isEmpty = (name == NULL || name[0] == '\0');

	for (int i = 0; i < repo->length; i++) {
		if (isEmpty || strstr(repo->medicines[i].name, name) != NULL) {
			(*found_medicines)[*length] = repo->medicines[i];
			(*length)++;
		}
	}

}

void sortMedicinesAlphabetically(Medicine** medicines, int* length)
{
	for (int i = 0; i < *length - 1; i++)
	{
		for (int j = i + 1; j < *length; j++)
		{
			if (strcmp((*medicines)[i].name, (*medicines)[j].name) > 0)
			{
				Medicine aux = (*medicines)[i];
				(*medicines)[i] = (*medicines)[j];
				(*medicines)[j] = aux;
			}
		}
	}
}

void filterMedicines(Repository* repo, Medicine** found_medicines, int* length, char name[])
{
	*length = 0;
	*found_medicines = (Medicine*)malloc(repo->length * sizeof(Medicine));
	findMedicinesWithString(repo, name, found_medicines, length);
	sortMedicinesAlphabetically(found_medicines, length);
}

void sortByQuantity(Medicine** medicines, int* length)
{
	bool swapped;
	for (int i = 0; i < *length - 1; i++)
	{
		swapped = false;
		for (int j = 0; j < *length - i - 1; j++)
		{
			if ((*medicines)[j].quantity < (*medicines)[j + 1].quantity)
			{
				Medicine aux = (*medicines)[j + 1];
				(*medicines)[j + 1] = (*medicines)[j];
				(*medicines)[j] = aux;
				swapped = true;
			}
		}
		if (!swapped)
			break;
	}
}

void filterMedicinesByNameDescendingByConcentartion(Repository* repo, Medicine** found_medicines, int* length, char name[]) {
	*length = 0;
	*found_medicines = (Medicine*)malloc(repo->length * sizeof(Medicine));
	findMedicinesWithString(repo, name, found_medicines, length);
	sortMedicinesByConcentration(found_medicines, length);
}

void sortMedicinesByConcentration(Medicine** medicines, int* length)
{
	bool swapped;
	for (int i = 0; i < *length - 1; i++)
	{
		swapped = false;
		for (int j = 0; j < *length - i - 1; j++)
		{
			if ((*medicines)[j].concentration < (*medicines)[j + 1].concentration)
			{
				Medicine aux = (*medicines)[j + 1];
				(*medicines)[j + 1] = (*medicines)[j];
				(*medicines)[j] = aux;
				swapped = true;
			}
		}
		if (!swapped)
			break;
	}
}

void filterByQuantity(Repository* repo, Medicine** found_medicines, int* length)
{
	(*found_medicines) = (Medicine*)malloc(repo->capacity * sizeof(Medicine));
	(*length) = 0;
	for (int i = 0; i < repo->length; i++)
	{
		(*found_medicines)[(*length)] = repo->medicines[i];
		(*length)++;
	}
	sortByQuantity(found_medicines, length);
}


void shortInSupply(Repository* repo, Medicine** found_medicines, int* length, int x)
{
	(*found_medicines) = (Medicine*)malloc(repo->capacity * sizeof(Medicine));
	(*length) = 0;
	for (int i = 0; i < repo->length; i++)
	{
		if (repo->medicines[i].quantity <= x)
		{
			(*found_medicines)[(*length)] = repo->medicines[i];
			(*length)++;
		}
	}
}