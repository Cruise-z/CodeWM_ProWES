#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= 10;  // Move left by 10 units
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += 10;  // Move right by 10 units
}

// Set the position of the paddle
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Get the x coordinate of the paddle
int Paddle::getX() const {
    return x_;
}

// Get the y coordinate of the paddle
int Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
int Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
int Paddle::getHeight() const {
    return height_;
}