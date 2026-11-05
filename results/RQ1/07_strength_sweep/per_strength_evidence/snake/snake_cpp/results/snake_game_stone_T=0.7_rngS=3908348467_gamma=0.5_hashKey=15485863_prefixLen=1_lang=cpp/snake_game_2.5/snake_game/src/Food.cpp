#include "Food.h"
#include <random>

Food::Food() : present_(false) {
    // Initialize with no food present
    position_ = {0, 0};
}

void Food::generate() {
    // Simple random generation for demonstration
    // In a real implementation, this would avoid positions overlapping with snake
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_ = {dis_x(gen), dis_y(gen)};
    present_ = true;
}

void Food::consume() {
    present_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isPresent() const {
    return present_;
}