#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(10.0f), height_(50.0f), vy_(0.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= 10.0f;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += 10.0f;
}

// Get the paddle's current x position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's current y position
float Paddle::getY() const {
    return y_;
}

// Get the paddle's width
float Paddle::getWidth() const {
    return width_;
}

// Get the paddle's height
float Paddle::getHeight() const {
    return height_;
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the paddle's vertical velocity
float Paddle::getVelocityY() const {
    return vy_;
}

// Set the paddle's vertical velocity
void Paddle::setVelocityY(float vy) {
    vy_ = vy;
}