#include "Paddle.h"

// Default constructor
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f) {}

// Parameterized constructor
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Getters
float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

// Setters
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle horizontally
void Paddle::moveHorizontal(float deltaX) {
    x_ += deltaX;
}

// Move the paddle vertically
void Paddle::moveVertical(float deltaY) {
    y_ += deltaY;
}