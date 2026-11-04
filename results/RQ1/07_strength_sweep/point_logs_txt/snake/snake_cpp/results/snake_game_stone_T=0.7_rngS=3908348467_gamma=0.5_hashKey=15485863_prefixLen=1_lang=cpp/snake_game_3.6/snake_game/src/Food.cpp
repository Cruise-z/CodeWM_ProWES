#include "Food.h"
#include <random>

Food::Food()
    : position_(0, 0),
      consumed_(true) {
    // Initialize food as consumed to ensure it gets generated on first use
}

void Food::generate(int width, int height) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    // Generate random position within map bounds
    position_ = Point(dis_x(gen), dis_y(gen));
    
    // Mark food as not consumed
    consumed_ = false;
}

void Food::consume() {
    // Mark the food as consumed
    consumed_ = true;
}

Point Food::getPosition() const {
    // Return the current position of the food
    return position_;
}

void Food::setPosition(const Point& position) {
    // Set the position of the food
    position_ = position;
}

bool Food::isConsumed() const {
    // Return whether the food has been consumed
    return consumed_;
}