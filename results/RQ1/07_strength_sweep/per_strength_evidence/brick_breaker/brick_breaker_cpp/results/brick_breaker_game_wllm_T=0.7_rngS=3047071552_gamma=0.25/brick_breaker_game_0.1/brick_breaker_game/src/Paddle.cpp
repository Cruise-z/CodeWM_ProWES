#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= 10.0f; // Move left by 10 units
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += 10.0f; // Move right by 10 units
}

// Set the paddle's position
void Paddle::setPosition(float x) {
    x_ = x;
}

// Get the paddle's x position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's width
float Paddle::getWidth() const {
    return WIDTH_;
}