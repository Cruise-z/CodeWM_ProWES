#include "Food.h"
#include <random>

Food::Food()
    : position_({0, 0}),
      available_(false) {
}

void Food::generate(int width, int height) {
    // Generate random position within map boundaries
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    position_ = {dis_x(gen), dis_y(gen)};
    available_ = true;
}

void Food::consume() {
    available_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isAvailable() const {
    return available_;
}