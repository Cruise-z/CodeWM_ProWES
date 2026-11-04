#include "Food.h"
#include <random>

Food::Food() : consumed_(true) {
    // Food starts as consumed and will be generated before first use
}

Food::~Food() = default;

void Food::generate(int map_width, int map_height) {
    // Ensure valid map dimensions
    if (map_width <= 0 || map_height <= 0) {
        return;
    }
    
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    // Generate random position within map bounds
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Mark food as not consumed
    consumed_ = false;
}

void Food::consume() {
    // Mark food as consumed
    consumed_ = true;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}

void Food::setPosition(const Position& pos) {
    position_ = pos;
    consumed_ = false;
}