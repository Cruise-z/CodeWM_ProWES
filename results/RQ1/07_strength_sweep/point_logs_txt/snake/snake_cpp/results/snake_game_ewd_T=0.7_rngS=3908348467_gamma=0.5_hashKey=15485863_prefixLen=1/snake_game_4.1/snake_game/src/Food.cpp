#include "Food.h"
#include <random>

Food::Food() : present_(false) {
    // Initialize with a default invalid position
    position_ = {0, 0};
}

void Food::generate(int width, int height) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    // Generate random position within map bounds
    position_ = {dis_x(gen), dis_y(gen)};
    present_ = true;
}

void Food::consume() {
    // Mark food as consumed
    present_ = false;
}

const std::pair<int, int>& Food::getPosition() const {
    return position_;
}

void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}

bool Food::isPresent() const {
    return present_;
}