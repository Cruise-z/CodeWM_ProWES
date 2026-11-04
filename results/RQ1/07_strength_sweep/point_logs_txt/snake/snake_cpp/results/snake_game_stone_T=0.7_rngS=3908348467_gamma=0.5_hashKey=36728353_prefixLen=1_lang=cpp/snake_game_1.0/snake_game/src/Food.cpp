#include "Food.h"
#include <random>

Food::Food() : present_(false) {
    // Initialize with default position (0, 0) when not present
    position_ = {0, 0};
}

void Food::generate(std::pair<int, int> position) {
    position_ = position;
    present_ = true;
}

void Food::consume() {
    // Mark food as not present when consumed
    present_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isPresent() const {
    return present_;
}