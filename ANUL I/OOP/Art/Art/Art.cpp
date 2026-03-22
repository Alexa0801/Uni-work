#include "Art.h"
#include <qcombobox.h>
#include<string>
#include <qmessagebox.h>
Art::Art(Service* service, User* user, QWidget *parent)
    : QWidget(parent)
{
	this->service = service;
	this->service->addObserver(this);
	this->user = user;

    ui.setupUi(this);
	if (user->getType() != "admin") {
		ui.addBtn->hide();
		ui.name->hide();
		ui.category->hide();
		ui.price->hide();
		ui.label->hide();
		ui.label_2->hide();
		ui.label_3->hide();
	}

	if (user->getType() == "admin") {
		ui.bidBtn->hide();
		ui.biddedPrice->hide();
		ui.biddedDate->hide();
		ui.label_4->hide();
	}
	vector<string> categories = this->service->getCategories();
	ui.comboBox->addItem("All");
	for (const auto& category : categories)
	{
		ui.comboBox->addItem(QString::fromStdString(category));
	}
	connect(ui.addBtn, &QPushButton::clicked, this, &Art::onAddBtnClicked);
	connect(ui.bidBtn, &QPushButton::clicked, this, &Art::onBidBtnClicked);
	connect(ui.comboBox, QOverload<int>::of(&QComboBox::currentIndexChanged),
		this, &Art::updateList);
	connect(ui.itemsList, &QListWidget::currentRowChanged, this, &Art::onItemSelected);
	this->updateList();
}

Art::~Art()
{
	service->removeObserver(this);
}

void Art::updateList()
{
	this->ui.itemsList->clear();
	std::string selectedCategory = ui.comboBox->currentText().toStdString();
	std::vector<Item*> items;
	if (selectedCategory == "All") {
		items = service->getSortedItems();
	}
	else {
		items = service->getItemsByCategory(selectedCategory);
	}
	for (auto item : items)
	{
		QListWidgetItem* itemWidget = new QListWidgetItem(QString::fromStdString(item->getName()) + " " + QString::fromStdString(item->getCategory()) + " " + QString::fromStdString(std::to_string(item->getPrice())));
		this->ui.itemsList->addItem(itemWidget);
	}
}

void Art::update()
{
	updateList();
}

void Art::onItemSelected(int row)
{
	ui.offers->clear();
	std::string selectedCategory = ui.comboBox->currentText().toStdString();
	std::vector<Item*> items;
	if (selectedCategory == "All") {
		items = service->getSortedItems();
	}
	else {
		items = service->getItemsByCategory(selectedCategory);
	}
	if (row < 0 || row >= (int)items.size()) return;

	Item* selectedItem = items[row];
	std::vector<Offer> offers = selectedItem->getOffers();

	// Sort offers descending by date (assuming Offer.date is "YYYY-MM-DD")
	std::sort(offers.begin(), offers.end(), [](const Offer& a, const Offer& b) {
		return a.date > b.date;
		});

	for (const auto& offer : offers) {
		QString offerStr = QString::fromStdString(
			std::to_string(offer.userId) + " " + offer.date + " " + std::to_string(offer.offeredPrice)
		);
		ui.offers->addItem(offerStr);
	}

}

void Art::onBidBtnClicked()
{
	int row = ui.itemsList->currentRow();
	if (row < 0) {
		QMessageBox::warning(this, "No Selection", "Please select an item to bid on.");
		return;
	}

	std::string selectedCategory = ui.comboBox->currentText().toStdString();
	std::vector<Item*> items;
	if (selectedCategory == "All") {
		items = service->getSortedItems();
	}
	else {
		items = service->getItemsByCategory(selectedCategory);
	}
	if (row >= (int)items.size()) return;

	Item* selectedItem = items[row];
	int currentPrice = selectedItem->getPrice();

	int offeredPrice = ui.biddedPrice->text().toInt();

	if (offeredPrice <= currentPrice) {
		QMessageBox::warning(this, "Bid Error", "Offered price must be greater than the current price.");
		return;
	}

	Offer offer;
	offer.userId = user->getId();
	offer.date = ui.biddedDate->text().toStdString();
	offer.offeredPrice = offeredPrice;

	// Update item
	std::vector<Offer> offers = selectedItem->getOffers();
	offers.push_back(offer);
	selectedItem->setOffers(offers);
	selectedItem->setPrice(offeredPrice);

	service->updateItem(selectedItem);

	updateList();
	onItemSelected(row); // Refresh offers list for the selected item
	ui.biddedPrice->clear();

}

void Art::onAddBtnClicked() {
	if (user->getType() != "admin") {
		QMessageBox::warning(this, "Permission Denied", "Only administrators can add items.");
		return;
	}
	QString name = ui.name->text();
	QString category = ui.category->text();
	QString priceStr = ui.price->text();

	if (name.trimmed().isEmpty()) {
		QMessageBox::warning(this, "Input Error", "Name cannot be empty.");
		return;
	}

	int price = stoi(priceStr.toStdString());
	if (price <= 0) {
		QMessageBox::warning(this, "Input Error", "Price must be greater than zero.");
		return;
	}

	Item* newItem = new Item(name.toStdString(), category.toStdString(), price);
	service->addItem(newItem);

	updateList();
	ui.name->clear();
	ui.category->clear();
	ui.price->clear();
}

	