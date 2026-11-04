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

// Setter implementations
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Movement logic implementations
void Paddle::moveLeft() {
    x_ -= 10;
}

void Paddle::moveRight() {
    x_ += 10;
}