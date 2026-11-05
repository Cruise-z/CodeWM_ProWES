#include "Food.h"
#include <cstdlib>
#include <ctime>

Food::Food()
    : position_(std::nullopt) {
    // Seed random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

void Food::generate(const Position& position) {
    position_ = position;
}

void Food::consume() {
    position_ = std::nullopt;
}

bool Food::exists() const {
    return position_.has_value();
}

std::optional<Position> Food::getPosition() const {
    return position_;
}