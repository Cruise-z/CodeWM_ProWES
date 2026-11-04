#include "Food.h"
#include <random>

Food::Food()
    : position_(0, 0),
      available_(false) {}

void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> width_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> height_dist(0, map.getHeight() - 1);
    
    // Generate random position
    int x = width_dist(gen);
    int y = height_dist(gen);
    
    // Set the position and mark as available
    position_ = std::make_pair(x, y);
    available_ = true;
}

void Food::consume() {
    // Mark food as consumed
    available_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isAvailable() const {
    return available_;
}