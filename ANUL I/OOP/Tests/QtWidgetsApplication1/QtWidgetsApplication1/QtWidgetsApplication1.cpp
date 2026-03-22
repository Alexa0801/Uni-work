#include "QtWidgetsApplication1.h"
#include <QMessageBox>

QtWidgetsApplication1::QtWidgetsApplication1(Repository& repo, QWidget* parent)
    : QWidget(parent), repository(repo)
{
    ui.setupUi(this);
    populateTable();
    connect(ui.filterButton, &QPushButton::clicked, this, &QtWidgetsApplication1::onFilterClicked);
    connect(ui.totalButton, &QPushButton::clicked, this, &QtWidgetsApplication1::onTotalClicked);
}


void QtWidgetsApplication1::populateTable()
{
	ui.listWidget->clear();
	for (const auto& bill : repository.getAll()) {
		QString itemText = QString::fromStdString(bill.getName() + " - " + bill.getSerialNumber() + " - " + std::to_string(bill.getPrice()) + " - " + bill.getIsPaid());
		ui.listWidget->addItem(itemText);
	}	

}

QtWidgetsApplication1::~QtWidgetsApplication1()
{}
void QtWidgetsApplication1::onTotalClicked()
{
    QString name = ui.lineEdit->text().trimmed();

    double total = 0.0;
    if (name.isEmpty()) {
        // Sum all prices if name is empty
        for (const auto& bill : repository.getAll()) {
            total += bill.getPrice();
        }
        QMessageBox::information(this, "Total Price",
            "Total price for all bills: " + QString::number(total));
    }
    else {
        // Sum prices for bills with the given name
        for (const auto& bill : repository.getAll()) {
            if (QString::fromStdString(bill.getName()) == name) {
                total += bill.getPrice();
            }
        }
        QMessageBox::information(this, "Total Price",
            "Total price for bills with name \"" + name + "\": " + QString::number(total));
    }
}


void QtWidgetsApplication1::onLineEditTextChanged(const QString& text)
{
	// TODO: Implement the logic you want when the line edit text changes
}

void QtWidgetsApplication1::onFilterClicked()
{

	for (int i = 0; i < ui.listWidget->count(); ++i) {
		QListWidgetItem* item = ui.listWidget->item(i);
		if (item->text().contains("Unpaid") || item->text().contains("false")) {
			item->setBackground(Qt::red);
		}
	
	}

}


