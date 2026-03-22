#include "Test3.h"
#include <QMessageBox>

Test3::Test3(Repository& repo, QWidget *parent)
	: QWidget(parent), repository(repo)
{
    ui.setupUi(this);
	populateTable();
	connect(ui.addButton, &QPushButton::clicked, this, &Test3::onAddClicked);
	connect(ui.solutionButton, &QPushButton::clicked, this, &Test3::onSolutionClicked);
}



Test3::~Test3()
{}

void Test3::onAddClicked() {
	double a = ui.aLineEdit->text().toDouble();
	double b = ui.bLineEdit->text().toDouble();
	double c = ui.cLineEdit->text().toDouble();
	Equation equation(a, b, c);
	repository.addEquation(equation);
	populateTable();
	ui.aLineEdit->clear();
	ui.bLineEdit->clear();
	ui.cLineEdit->clear();
}

void Test3::onSolutionClicked()
{
	std::vector<Equation> equations = repository.getAll();
	double a = equations[ui.listWidget->currentRow()].getA();
	double b = equations[ui.listWidget->currentRow()].getB();
	double c = equations[ui.listWidget->currentRow()].getC();
	double discriminant = b * b - 4 * a * c;
	if (discriminant > 0) {
		double x1 = (-b + sqrt(discriminant)) / (2 * a);
		double x2 = (-b - sqrt(discriminant)) / (2 * a);
		QString message = QString("The equation has two solutions: x1 = %1, x2 = %2").arg(x1).arg(x2);
		QMessageBox::information(this, "Solutions", message);
	}
	else if (discriminant == 0) {
		double x = -b / (2 * a);
		QString message = QString("The equation has one solution: x = %1").arg(x);
		QMessageBox::information(this, "Solution", message);
	}
	else {
		QMessageBox::information(this, "No Real Solutions", "The equation has no real solutions.");
	}
}

void Test3::populateTable()
{
	ui.listWidget->clear();
	for (const auto& equation : repository.getAll()) {
		double a = equation.getA();
		double b = equation.getB();
		double c = equation.getC();
		double discriminant = b * b - 4 * a * c;
		std::string equationString = std::to_string(equation.getA()) + "*x^2 + " + std::to_string(equation.getB()) + "*x + " + std::to_string(equation.getC());
		QString itemText = QString::fromStdString(equationString);
		ui.listWidget->addItem(itemText);
		if (discriminant > 0) {
			ui.listWidget->item(ui.listWidget->count() - 1)->setBackground(Qt::darkGreen);
		}
	}

}

