#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle horizontally by delta_x pixels
void Paddle::move(int delta_x) {
    x_ += delta_x;
}

// Get the current X coordinate
int Paddle::getX() const {
    return x_;
}

// Get the current Y coordinate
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

// Set the X coordinate
void Paddle::setX(int x) {
    x_ = x;
}

// Set the Y coordinate
void Paddle::setY(int y) {
    y_ = y;
}