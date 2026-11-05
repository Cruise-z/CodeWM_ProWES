#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() : x_(100.0f), y_(250.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= kSpeed;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += kSpeed;
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the paddle's current x-position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's current y-position
float Paddle::getY() const {
    return y_;
}

// Get the paddle's width
float Paddle::getWidth() const {
    return kWidth;
}

// Get the paddle's height
float Paddle::getHeight() const {
    return kHeight;
}

// Static member definitions
const float Paddle::kWidth = 20.0f;
const float Paddle::kHeight = 100.0f;
const float Paddle::kSpeed = 5.0f;