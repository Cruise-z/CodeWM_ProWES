#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Getter for x coordinate
int Paddle::getX() const {
    return x_;
}

// Getter for y coordinate
int Paddle::getY() const {
    return y_;
}

// Getter for width
int Paddle::getWidth() const {
    return width_;
}

// Getter for height
int Paddle::getHeight() const {
    return height_;
}

// Setter for position
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= 10;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += 10;
}