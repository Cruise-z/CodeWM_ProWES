#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Getter implementations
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

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= 10;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += 10;
}

// Reset the paddle position
void Paddle::reset(int x, int y) {
    x_ = x;
    y_ = y;
}