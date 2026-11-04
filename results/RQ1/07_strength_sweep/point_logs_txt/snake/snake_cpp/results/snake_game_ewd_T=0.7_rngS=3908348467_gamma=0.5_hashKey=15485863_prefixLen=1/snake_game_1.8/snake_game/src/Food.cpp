#include "Food.h"
#include <random>

Food::Food() : position_(0, 0), consumed_(true) {}

void Food::generate(uint32_t map_width, uint32_t map_height) {
    // Generate random position within map bounds
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<uint32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<uint32_t> y_dist(0, map_height - 1);
    
    position_ = Position(static_cast<int32_t>(x_dist(gen)), static_cast<int32_t>(y_dist(gen)));
    consumed_ = false;
}

void Food::consume() {
    consumed_ = true;
}

Position Food::getPosition() const {
    return position_;
}

void Food::setPosition(const Position& position) {
    position_ = position;
}

bool Food::isConsumed() const {
    return consumed_;
}