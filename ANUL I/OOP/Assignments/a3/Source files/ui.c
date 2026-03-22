#include "ui.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <math.h>

void uiAddMedicine(Service* service) {
    char name[100];
    float concentration;
    int quantity;
    float price;

    printf("Name: ");
    while (getchar() != '\n');  // Clear buffer before using fgets
    fgets(name, sizeof(name), stdin);
    name[strcspn(name, "\n")] = '\0';  // Remove newline character

    printf("Concentration: ");
    if (scanf("%f", &concentration) != 1 || concentration <= 0 || concentration > 100) {
        printf("Concentration must be between 0 and 100!\n");
        while (getchar() != '\n');
        return;
    }

    printf("Quantity: ");
    if (scanf("%d", &quantity) != 1 || quantity <= 0) {
        printf("Quantity must be a positive integer!\n");
        while (getchar() != '\n');
        return;
    }

    printf("Price: ");
    if (scanf("%f", &price) != 1 || price <= 0) {
        printf("Price must be a positive number!\n");
        while (getchar() != '\n');
        return;
    }

    serviceAddMedicine(service, name, concentration, quantity, price);
}

void uiRemoveMedicine(Service* service) {
    char name[100];
    double concentration;
    int quantity;

    printf("Name: ");
    scanf("%s", name);

    printf("Concentration: ");
    scanf("%lf", &concentration);

    printf("Quantity: ");
    if (scanf("%d", &quantity) != 1 || quantity <= 0) {
        printf("Quantity must be a positive integer!\n");
        while (getchar() != '\n');
        return;
    }

    serviceRemoveMedicine(service, name, concentration, quantity);
}

void uiUpdateMedicineQuantity(Service* service) {
    char name[100];
    double concentration;
    int new_quantity;

    printf("Name: ");
    scanf("%s", name);

    printf("Concentration: ");
    scanf("%lf", &concentration);

    printf("New quantity: ");
    if (scanf("%d", &new_quantity) != 1 || new_quantity <= 0) {
        printf("Quantity must be a positive integer!\n");
        while (getchar() != '\n');
        return;
    }

    serviceUpdateMedicineQuantity(service, name, concentration, new_quantity);
}

void uiUpdateMedicinePrice(Service* service) {
    char name[100];
    double concentration;
    float new_price;

    printf("Name: ");
    scanf("%s", name);

    printf("Concentration: ");
    scanf("%lf", &concentration);

    printf("New price: ");
    if (scanf("%f", &new_price) != 1 || new_price <= 0) {
        printf("Price must be a positive number!\n");
        while (getchar() != '\n');
        return;
    }

    serviceUpdateMedicinePrice(service, name, concentration, new_price);
}

void uiUpdateMedicineName(Service* service) {
    char name[100];
    double concentration;
    char new_name[100];

    printf("Name: ");
    scanf("%s", name);

    printf("Concentration: ");
    scanf("%lf", &concentration);

    printf("New name: ");
    while (getchar() != '\n');  // Clear buffer before fgets
    fgets(new_name, sizeof(new_name), stdin);
    new_name[strcspn(new_name, "\n")] = '\0';

    serviceUpdateMedicineName(service, name, concentration, new_name);
}

void uiUpdateMedicineConcentration(Service* service) {
    char name[100];
    double concentration;
    double new_concentration;

    printf("Name: ");
    scanf("%s", name);

    printf("Concentration: ");
    scanf("%lf", &concentration);

    printf("New concentration: ");
    if (scanf("%lf", &new_concentration) != 1 || new_concentration <= 0 || new_concentration > 100) {
        printf("Concentration must be between 0 and 100!\n");
        while (getchar() != '\n');
        return;
    }

    serviceUpdateMedicineConcentration(service, name, concentration, new_concentration);
}

void uiPrintAll(Service* service) {
    Medicine* medicines = NULL;
    int length = 0;

    servicePrintAll(service, &medicines, &length);
    for (int i = 0; i < length; i++) {
        printf("Name: %s, Concentration: %.3lf, Quantity: %d, Price: %.2f\n",
            medicines[i].name, medicines[i].concentration, medicines[i].quantity, medicines[i].price);
    }
    free(medicines);
}

void uiFilterMedicines(Service* service) {
    char name[100];

    printf("String: ");
    scanf("%s", name);

    int len = 0;
    Medicine* found_medicines = NULL;
    serviceFilterMedicines(service, &found_medicines, &len, name);

    for (int i = 0; i < len; i++) {
        printf("Name: %s, Concentration: %.3lf, Quantity: %d, Price: %.2f\n",
            found_medicines[i].name, found_medicines[i].concentration, found_medicines[i].quantity, found_medicines[i].price);
    }
    free(found_medicines);
}

void uiFilterByNameDescendingByConcentration(Service* service) {
    char name[100];

    printf("String: ");
    scanf("%s", name);

    int len = 0;
    Medicine* found_medicines = NULL;
    serviceFilterMedicinesByNameDescendingByConcentration(service, &found_medicines, &len, name);

    for (int i = 0; i < len; i++) {
        printf("Name: %s, Concentration: %.3lf, Quantity: %d, Price: %.2f\n",
            found_medicines[i].name, found_medicines[i].concentration, found_medicines[i].quantity, found_medicines[i].price);
    }
    free(found_medicines);
}

void uiFilterByQuantity(Service* service) {
    int len = 0;
    Medicine* found_medicines = NULL;

    serviceFilterByQuantity(service, &found_medicines, &len);
    for (int i = 0; i < len; i++) {
        printf("Name: %s, Concentration: %.3lf, Quantity: %d, Price: %.2f\n",
            found_medicines[i].name, found_medicines[i].concentration, found_medicines[i].quantity, found_medicines[i].price);
    }
    free(found_medicines);
}

void uiShortSupply(Service* service) {
    int x;

    printf("x: ");
    scanf("%d", &x);

    int len = 0;
    Medicine* found_medicines = NULL;
    serviceShortInSupply(service, &found_medicines, &len, x);

    for (int i = 0; i < len; i++)
        printf("Name: %s, Concentration: %.3lf, Quantity: %d, Price: %.2f\n",
            found_medicines[i].name, found_medicines[i].concentration, found_medicines[i].quantity, found_medicines[i].price);

    free(found_medicines);
}

void printMenu() {
    printf("\n1. Add medicine\n");
    printf("2. Remove medicine\n");
    printf("3. Update medicine quantity\n");
    printf("4. Update medicine price\n");
    printf("5. Update medicine name\n");
    printf("6. Update medicine concentration\n");
    printf("7. Print all\n");
    printf("8. Filter medicines\n");
    printf("9. Filter by quantity\n");
    printf("10. Show short in supply (less than a given x)\n");
    printf("11. Filter by name, descending by concentration\n");
    printf("0. Exit\n\n");
}

void add10Medicines(Service* service) {
    serviceAddMedicine(service, "Paracetamol", 43, 23, 14);
    serviceAddMedicine(service, "Nurofen", 50, 32, 12);
    serviceAddMedicine(service, "Aspirin", 15, 22, 32);
    serviceAddMedicine(service, "Vitamin C", 99, 32, 13);
    serviceAddMedicine(service, "Vitamin D", 55, 47, 16);
    serviceAddMedicine(service, "Vitamin E", 23, 54, 32);
    serviceAddMedicine(service, "Vitamin K", 65, 67, 52);
    serviceAddMedicine(service, "Vitamin B", 56, 43, 56);
    serviceAddMedicine(service, "Atacand", 23, 21, 36);
    serviceAddMedicine(service, "Strepsils", 41, 12, 9);
}

void ui(Repository* repo, Service* service) {
    add10Medicines(service);

    while (1) {
        printMenu();
        printf("Choose an option:\n");

        int option;
        scanf("%d", &option);
        if (option == 0)
            break;

        switch (option) {
        case 1: uiAddMedicine(service); break;
        case 2: uiRemoveMedicine(service); break;
        case 3: uiUpdateMedicineQuantity(service); break;
        case 4: uiUpdateMedicinePrice(service); break;
        case 5: uiUpdateMedicineName(service); break;
        case 6: uiUpdateMedicineConcentration(service); break;
        case 7: uiPrintAll(service); break;
        case 8: uiFilterMedicines(service); break;
        case 9: uiFilterByQuantity(service); break;
        case 10: uiShortSupply(service); break;
        case 11: uiFilterByNameDescendingByConcentration(service); break;
        default: printf("Invalid option!\n"); break;
        }
    }

    destroyRepository(repo);
}
