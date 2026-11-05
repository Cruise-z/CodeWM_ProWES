#include "Food.h"
#include <random>

Food::Food()
    : position_(0, 0),
      available_(false) {}

void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // Generate random coordinates until we find an unoccupied position
    int x, y;
    do {
        x = dis_x(gen);
        y = dis_y(gen);
    } while (map.isSnakeOccupied({x, y}));
    
    // Set the food position
    position_ = {x, y};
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