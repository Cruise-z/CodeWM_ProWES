#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= 10;  // Move left by 10 pixels
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += 10;  // Move right by 10 pixels
}

// Getters
int Paddle::getX() const {
    return x_;
}

int Paddle::getY() const {
    return y_;
}

int Paddle::getWidth() const {
    return width_;
}

int Paddle::getHeight() const {
    return height_;
}

// Setters
void Paddle::setX(int x) {
    x_ = x;
}

void Paddle::setY(int y) {
    y_ = y;
}