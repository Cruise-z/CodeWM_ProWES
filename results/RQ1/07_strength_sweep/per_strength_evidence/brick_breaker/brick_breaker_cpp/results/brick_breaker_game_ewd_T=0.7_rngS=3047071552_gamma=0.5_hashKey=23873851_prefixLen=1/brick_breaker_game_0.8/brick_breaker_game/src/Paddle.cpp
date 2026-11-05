#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= 5.0f; // Move left by 5 units
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += 5.0f; // Move right by 5 units
}

// Get the current x coordinate
float Paddle::getX() const {
    return x_;
}

// Get the current y coordinate
float Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}

// Set the x coordinate
void Paddle::setX(float x) {
    x_ = x;
}

// Set the y coordinate
void Paddle::setY(float y) {
    y_ = y;
}