#include "a8a9.h"
#include <QHeaderView>
#include <QMessageBox>
#include <QInputDialog>
#include <QLineEdit>
#include <QComboBox>
#include <QDialog>
#include <QListWidget>
#include <QStringList>
#include <QLabel>
#include <QPixmap>
#include <qshortcut.h>
#include "BasketModel.h"

// Helper function to create a QLabel with the photo
QLabel* createPhotoLabel(const QString& photoPath) {
    return new ImageLabel(photoPath);
}


// ------------------- AdminWindow Implementation -------------------

AdminWindow::AdminWindow(Repository& repo, QWidget* parent)
    : QWidget(parent), repository(repo)
{
    table = new QTableWidget(this);
    table->setMinimumSize(800, 400);

    displayModeComboBox = new QComboBox(this);
    displayModeComboBox->addItem("Detailed");
    displayModeComboBox->addItem("Short");

    addButton = new QPushButton("Add", this);
    removeButton = new QPushButton("Remove", this);
    updateButton = new QPushButton("Update", this);

    QHBoxLayout* topLayout = new QHBoxLayout;
    topLayout->addWidget(displayModeComboBox);
    topLayout->addStretch();

    QHBoxLayout* buttonLayout = new QHBoxLayout;
    buttonLayout->addWidget(addButton);
    buttonLayout->addWidget(removeButton);
    buttonLayout->addWidget(updateButton);

    QVBoxLayout* mainLayout = new QVBoxLayout(this);
    mainLayout->addLayout(topLayout);
    mainLayout->addWidget(table);
    mainLayout->addLayout(buttonLayout);
    setLayout(mainLayout);

    undoButton = new QPushButton("Undo", this);
    redoButton = new QPushButton("Redo", this);
    buttonLayout->addWidget(undoButton);
    buttonLayout->addWidget(redoButton);

    // Keyboard shortcuts
    new QShortcut(QKeySequence(Qt::CTRL | Qt::Key_Z), this, SLOT(onUndoClicked()));
    new QShortcut(QKeySequence(Qt::CTRL | Qt::Key_Y), this, SLOT(onRedoClicked()));


    populateTable();

    connect(addButton, &QPushButton::clicked, this, &AdminWindow::onAddClicked);
    connect(removeButton, &QPushButton::clicked, this, &AdminWindow::onRemoveClicked);
    connect(updateButton, &QPushButton::clicked, this, &AdminWindow::onUpdateClicked);
    connect(displayModeComboBox, &QComboBox::currentTextChanged, this, &AdminWindow::onDisplayModeChanged);
    connect(undoButton, &QPushButton::clicked, this, &AdminWindow::onUndoClicked);
    connect(redoButton, &QPushButton::clicked, this, &AdminWindow::onRedoClicked);

}

void AdminWindow::populateTable() {
    auto coats = repository.getAllTrenchCoats();
    QString mode = displayModeComboBox ? displayModeComboBox->currentText() : "Detailed";
    table->clearContents();
    if (mode == "Detailed") {
        table->setColumnCount(5);
        QStringList headers;
        headers << "Size" << "Color" << "Price" << "Quantity" << "Photo";
        table->setHorizontalHeaderLabels(headers);
        table->horizontalHeader()->setSectionResizeMode(QHeaderView::Stretch);
        table->setRowCount(static_cast<int>(coats.size()));
        for (int row = 0; row < static_cast<int>(coats.size()); ++row) {
            const auto& coat = coats[row];
            table->setItem(row, 0, new QTableWidgetItem(QString::number(coat.getSize())));
            table->setItem(row, 1, new QTableWidgetItem(QString::fromStdString(coat.getColor())));
            table->setItem(row, 2, new QTableWidgetItem(QString::number(coat.getPrice())));
            table->setItem(row, 3, new QTableWidgetItem(QString::number(coat.getQuantity())));
            QLabel* photoLabel = createPhotoLabel(QString::fromStdString(coat.getPhotograph()));
            table->setCellWidget(row, 4, photoLabel);
        }
    }
    else {
        table->setColumnCount(2);
        QStringList headers;
        headers << "Size" << "Color";
        table->setHorizontalHeaderLabels(headers);
        table->horizontalHeader()->setSectionResizeMode(QHeaderView::Stretch);
        table->setRowCount(static_cast<int>(coats.size()));
        for (int row = 0; row < static_cast<int>(coats.size()); ++row) {
            const auto& coat = coats[row];
            table->setItem(row, 0, new QTableWidgetItem(QString::number(coat.getSize())));
            table->setItem(row, 1, new QTableWidgetItem(QString::fromStdString(coat.getColor())));
        }
    }
}

void AdminWindow::onDisplayModeChanged(const QString&) {
    populateTable();
}

void AdminWindow::onAddClicked() {
    bool ok;
    int size = QInputDialog::getInt(this, "Add Trench Coat", "Size:", 38, 1, 100, 1, &ok);
    if (!ok) return;
    QString color = QInputDialog::getText(this, "Add Trench Coat", "Color:", QLineEdit::Normal, "", &ok);
    if (!ok || color.isEmpty()) return;
    double price = QInputDialog::getDouble(this, "Add Trench Coat", "Price:", 100.0, 0, 10000, 2, &ok);
    if (!ok) return;
    int quantity = QInputDialog::getInt(this, "Add Trench Coat", "Quantity:", 1, 0, 1000, 1, &ok);
    if (!ok) return;
    QString photo = QInputDialog::getText(this, "Add Trench Coat", "Photograph URL:", QLineEdit::Normal, "", &ok);
    if (!ok) return;

    TrenchCoat coat(size, color.toStdString(), price, quantity, photo.toStdString());
    if (repository.addTrenchCoat(coat)) {
        undoStack.push(std::make_unique<AddCommand>(repository, coat));
        while (!redoStack.empty()) redoStack.pop();
        populateTable();
    }
    else {
        QMessageBox::warning(this, "Add", "Trench coat already exists.");
    }
}

void AdminWindow::onRemoveClicked() {
    int row = table->currentRow();
    if (row < 0) { /* ... */ return; }
    auto coats = repository.getAllTrenchCoats();
    if (row >= 0 && row < static_cast<int>(coats.size())) {
        TrenchCoat removedCoat = coats[row];
        if (repository.removeTrenchCoat(row)) {
            undoStack.push(std::make_unique<RemoveCommand>(repository, removedCoat, row));
            while (!redoStack.empty()) redoStack.pop();
            populateTable();
        }
    }
    else {
        QMessageBox::warning(this, "Remove", "Failed to remove trench coat.");
    }
}

void AdminWindow::onUpdateClicked() {
    int row = table->currentRow();
    if (row < 0) {
        QMessageBox::warning(this, "Update", "Please select a row to update.");
        return;
    }
    bool ok;
    auto coats = repository.getAllTrenchCoats();
    TrenchCoat oldCoat = coats[row];
    int size = QInputDialog::getInt(this, "Update Trench Coat", "Size:", table->item(row, 0)->text().toInt(), 1, 100, 1, &ok);
    if (!ok) return;
    QString color = QInputDialog::getText(this, "Update Trench Coat", "Color:", QLineEdit::Normal, table->item(row, 1)->text(), &ok);
    if (!ok || color.isEmpty()) return;
    double price = QInputDialog::getDouble(this, "Update Trench Coat", "Price:", table->item(row, 2)->text().toDouble(), 0, 10000, 2, &ok);
    if (!ok) return;
    int quantity = QInputDialog::getInt(this, "Update Trench Coat", "Quantity:", table->item(row, 3)->text().toInt(), 0, 1000, 1, &ok);
    if (!ok) return;
    QString photo = QInputDialog::getText(this, "Update Trench Coat", "Photograph URL:", QLineEdit::Normal, table->item(row, 4) ? table->item(row, 4)->text() : "", &ok);
    if (!ok) return;

    TrenchCoat updatedCoat(size, color.toStdString(), price, quantity, photo.toStdString());
    if (repository.updateTrenchCoat(row, updatedCoat)) {
        undoStack.push(std::make_unique<UpdateCommand>(repository, row, oldCoat, updatedCoat));
        while (!redoStack.empty()) redoStack.pop();
        populateTable();
    }
    else {
        QMessageBox::warning(this, "Update", "Failed to update trench coat.");
    }
}

void AdminWindow::onUndoClicked() {
    if (!undoStack.empty()) {
        auto cmd = std::move(undoStack.top());
        undoStack.pop();
        cmd->undo();
        redoStack.push(std::move(cmd));
        populateTable();
    }
}

void AdminWindow::onRedoClicked() {
    if (!redoStack.empty()) {
        auto cmd = std::move(redoStack.top());
        redoStack.pop();
        cmd->redo();
        undoStack.push(std::move(cmd));
        populateTable();
    }
}


// ------------------- UserWindow Implementation -------------------

UserWindow::UserWindow(Repository& repo, QWidget* parent)
    : QWidget(parent), repository(repo)
{
    table = new QTableWidget(this);
    table->setMinimumSize(800, 400);
    table->setStyleSheet(R"(QTableWidget {
        background: qlineargradient(
            x1: 0, y1: 0, x2: 1, y2: 1,
            stop: 0 #FF0000,
            stop: 1 #0000FF
        );
    })");

    nextButton = new QPushButton("Next", this);
    addToBasketButton = new QPushButton("Add to Basket", this);
    showBasketButton = new QPushButton("Show Basket", this);
    saveBasketButton = new QPushButton("Save basket", this);
    displayBasketButton = new QPushButton("Display basket", this);
    fileTypeComboBox = new QComboBox(this);
    fileTypeComboBox->addItem("CSV");
    fileTypeComboBox->addItem("HTML");

    QHBoxLayout* topLayout = new QHBoxLayout;
    topLayout->addWidget(fileTypeComboBox);
    topLayout->addStretch();

    QHBoxLayout* buttonLayout = new QHBoxLayout;
    buttonLayout->addWidget(nextButton);
    buttonLayout->addWidget(addToBasketButton);
    buttonLayout->addWidget(showBasketButton);
    buttonLayout->addWidget(saveBasketButton);
    buttonLayout->addWidget(displayBasketButton);

    QVBoxLayout* mainLayout = new QVBoxLayout(this);
    mainLayout->addLayout(topLayout);
    mainLayout->addWidget(table);
    mainLayout->addLayout(buttonLayout);
    setLayout(mainLayout);

    coatsToIterate = repository.getAllTrenchCoats();
    currentCoatIndex = 0;

    // Set up table headers
    table->setColumnCount(5);
    QStringList headers;
    headers << "Size" << "Color" << "Price" << "Quantity" << "Photo";
    table->setHorizontalHeaderLabels(headers);
    table->horizontalHeader()->setSectionResizeMode(QHeaderView::Stretch);

    showCurrentCoat();

    connect(nextButton, &QPushButton::clicked, this, &UserWindow::onNextClicked);
    connect(addToBasketButton, &QPushButton::clicked, this, &UserWindow::onAddToBasketClicked);
    connect(showBasketButton, &QPushButton::clicked, this, &UserWindow::onShowBasketClicked);
    connect(saveBasketButton, &QPushButton::clicked, this, &UserWindow::onSaveBasketClicked);
    connect(displayBasketButton, &QPushButton::clicked, this, &UserWindow::onDisplayBasketClicked);
}

void UserWindow::populateTable(const std::vector<TrenchCoat>& coats) {
    table->setRowCount(static_cast<int>(coats.size()));
    for (int row = 0; row < static_cast<int>(coats.size()); ++row) {
        const auto& coat = coats[row];
        table->setItem(row, 0, new QTableWidgetItem(QString::number(coat.getSize())));
        table->setItem(row, 1, new QTableWidgetItem(QString::fromStdString(coat.getColor())));
        table->setItem(row, 2, new QTableWidgetItem(QString::number(coat.getPrice())));
        table->setItem(row, 3, new QTableWidgetItem(QString::number(coat.getQuantity())));
        QLabel* photoLabel = createPhotoLabel(QString::fromStdString(coat.getPhotograph()));
        table->setCellWidget(row, 4, photoLabel);
    }
}

void UserWindow::showCurrentCoat() {
    if (coatsToIterate.empty()) {
        table->setRowCount(0);
        return;
    }
    table->setRowCount(1);
    const auto& coat = coatsToIterate[currentCoatIndex];
    table->setItem(0, 0, new QTableWidgetItem(QString::number(coat.getSize())));
    table->setItem(0, 1, new QTableWidgetItem(QString::fromStdString(coat.getColor())));
    table->setItem(0, 2, new QTableWidgetItem(QString::number(coat.getPrice())));
    table->setItem(0, 3, new QTableWidgetItem(QString::number(coat.getQuantity())));
    QLabel* photoLabel = createPhotoLabel(QString::fromStdString(coat.getPhotograph()));
    table->setCellWidget(0, 4, photoLabel);
}

void UserWindow::onNextClicked() {
    if (coatsToIterate.empty()) return;
    currentCoatIndex = (currentCoatIndex + 1) % coatsToIterate.size();
    showCurrentCoat();
}

void UserWindow::onAddToBasketClicked() {
    if (coatsToIterate.empty()) return;
    basket.push_back(coatsToIterate[currentCoatIndex]);
    double totalPrice = 0.0;
    for (const auto& coat : basket) {
        totalPrice += coat.getPrice();
    }

    QMessageBox::information(
        this,
        "Basket",
        QString("Coat added to basket.\nTotal price: %1").arg(totalPrice)
    );

    currentCoatIndex = (currentCoatIndex + 1) % coatsToIterate.size();
    showCurrentCoat();

}

void UserWindow::onShowBasketClicked() {
    QDialog dialog(this);
    dialog.setWindowTitle("Basket");
    QVBoxLayout* layout = new QVBoxLayout(&dialog);

    QTableView* basketView = new QTableView(&dialog);
    BasketTableModel* model = new BasketTableModel(basket, basketView);
    basketView->setModel(model);
    basketView->horizontalHeader()->setSectionResizeMode(QHeaderView::Stretch);

    layout->addWidget(basketView);

    double totalPrice = 0.0;
    for (const auto& coat : basket) {
        totalPrice += coat.getPrice();
    }
    QLabel* totalLabel = new QLabel(QString("Total price: %1").arg(totalPrice), &dialog);
    layout->addWidget(totalLabel);

    dialog.setLayout(layout);
    dialog.exec();
}


void UserWindow::onSaveBasketClicked()
{
    int fileType;
    QString mode = fileTypeComboBox ? fileTypeComboBox->currentText() : "CSV";
    if (mode == "CSV")
        fileType = 1;
    else
        fileType = 2;
    if (fileType == 1) {
        CsvFileHandler csvHandler;
        csvHandler.saveToFile(basket, "basket.txt");
    }
    else if (fileType == 2) {
        HtmlFileHandler htmlHandler;
        htmlHandler.saveToFile(basket, "basket.html");
    }
}

void UserWindow::onDisplayBasketClicked()
{
    int fileType;
    QString mode = fileTypeComboBox ? fileTypeComboBox->currentText() : "CSV";
    if (mode == "CSV")
        fileType = 1;
    else
        fileType = 2;
    if (fileType == 1) {
        // Open CSV file with the default application
        std::string command = "start basket.txt";
        system(command.c_str());
    }
    else if (fileType == 2) {
        // Open HTML file with the default browser
        std::string command = "start basket.html";
        system(command.c_str());
    }
}


