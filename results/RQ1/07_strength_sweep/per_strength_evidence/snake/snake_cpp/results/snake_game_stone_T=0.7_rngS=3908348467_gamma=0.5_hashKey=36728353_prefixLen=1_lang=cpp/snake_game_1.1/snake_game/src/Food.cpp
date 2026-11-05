#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0}, 
      consumed_(true) {}  // Start as consumed so it gets generated on first use

void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // Generate random position within map boundaries
    position_ = {dis_x(gen), dis_y(gen)};
    consumed_ = false;
}

void Food::consume() {
    consumed_ = true;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}