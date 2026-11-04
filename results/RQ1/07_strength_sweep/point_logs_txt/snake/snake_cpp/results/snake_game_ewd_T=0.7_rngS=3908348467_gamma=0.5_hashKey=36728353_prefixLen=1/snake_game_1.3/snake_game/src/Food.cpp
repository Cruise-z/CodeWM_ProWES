#include "Food.h"
#include "Map.h"
#include <random>

Food::Food()
    : position_{0, 0},
      active_(false) {}

void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_width(0, map.getWidth() - 1);
    static std::uniform_int_distribution<> dis_height(0, map.getHeight() - 1);
    
    // Generate random position within map bounds
    position_ = {dis_width(gen), dis_height(gen)};
    
    // Mark food as active
    active_ = true;
}

void Food::consume() {
    // Mark food as inactive when consumed
    active_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

void Food::setPosition(std::pair<int, int> position) {
    position_ = position;
}

bool Food::isActive() const {
    return active_;
}