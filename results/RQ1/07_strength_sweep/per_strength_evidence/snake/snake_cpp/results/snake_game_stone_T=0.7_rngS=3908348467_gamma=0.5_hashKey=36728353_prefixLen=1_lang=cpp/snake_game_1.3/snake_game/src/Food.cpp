#include "Food.h"
#include "Map.h"
#include <random>

Food::Food()
    : position_{0, 0},
      active_(false) {}

void Food::generate(const Map& map) {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create uniform distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    position_ = {x_dist(gen), y_dist(gen)};
    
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