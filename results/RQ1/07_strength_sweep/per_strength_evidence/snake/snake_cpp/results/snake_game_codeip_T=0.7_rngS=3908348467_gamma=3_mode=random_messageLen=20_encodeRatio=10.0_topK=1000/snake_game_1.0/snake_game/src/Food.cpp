#include "Food.h"

Food::Food()
    : position_(0, 0),
      active_(false) {}

void Food::generate(std::pair<int, int> position) {
    position_ = position;
    active_ = true;
}

void Food::consume() {
    active_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isActive() const {
    return active_;
}