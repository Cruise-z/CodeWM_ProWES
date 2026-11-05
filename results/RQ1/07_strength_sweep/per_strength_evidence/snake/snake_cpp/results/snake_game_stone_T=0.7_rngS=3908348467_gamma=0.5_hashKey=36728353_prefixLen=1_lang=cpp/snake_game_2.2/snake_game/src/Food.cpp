#include "Food.h"
#include <random>

Food::Food() : position_{0, 0}, consumed_(true) {
    // Food is initially marked as consumed to trigger generation on first use
}

void Food::generate(int map_width, int map_height) {
    // Ensure map dimensions are valid
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    // Generate random position within map boundaries
    position_ = {dis_x(gen), dis_y(gen)};
    consumed_ = false;
}

void Food::consume() {
    consumed_ = true;
}

void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
    consumed_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}