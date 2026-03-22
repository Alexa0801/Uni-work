#include "Patients.h"

Patients::Patients(Service* service, Doctor* doc, QWidget *parent)
    : QWidget(parent)
{   
    this->service = service;
    this->doctor = doc;
    ui.setupUi(this);
	connect(ui.checkBox, &QCheckBox::checkStateChanged, this, &Patients::updateList);
    this->updateList();
}

Patients::~Patients()
{}

void Patients::updateList() {
    this->ui.patientsList->clear();
    vector<Patient*> patients;
	if (this->ui.checkBox->isChecked()) {
		patients = this->service->getPatientsForDoctor(this->doctor->getName());
	}
	else
        patients = this->service->getAscendingByDate();
    for (auto p : patients) {
        if (p->getSpecialisation() == this->doctor->getSpecialisation() || p->getDiagnosis() == "undiagnosed") {
            QListWidgetItem* itemWidget = new QListWidgetItem(QString::fromStdString(p->getName()) + " " + QString::fromStdString(p->getDiagnosis()) + " " + QString::fromStdString(p->getSpecialisation()) + " " + QString::fromStdString(p->getDoctor()) + " " + QString::fromStdString(p->getDate()));
			if (p->getDoctor() == this->doctor->getName())
				itemWidget->setBackground(Qt::darkGreen);
            this->ui.patientsList->addItem(itemWidget);
        }
    }
}
