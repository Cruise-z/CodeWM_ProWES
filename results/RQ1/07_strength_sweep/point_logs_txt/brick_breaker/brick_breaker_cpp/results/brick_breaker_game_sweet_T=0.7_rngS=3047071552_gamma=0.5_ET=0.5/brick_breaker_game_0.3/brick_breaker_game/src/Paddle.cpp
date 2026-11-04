#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(10.0f), height_(50.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Get the current position of the paddle
Paddle::Position Paddle::getPosition() const {
    return {x_, y_};
}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= 10.0f;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += 10.0f;
}

// Get the dimensions of the paddle
Paddle::Dimensions Paddle::getDimensions() const {
    return {width_, height_};
}