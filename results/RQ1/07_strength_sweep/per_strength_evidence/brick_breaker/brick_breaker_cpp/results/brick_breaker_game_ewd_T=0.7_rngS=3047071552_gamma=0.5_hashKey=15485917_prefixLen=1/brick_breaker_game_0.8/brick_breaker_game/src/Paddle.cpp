#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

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

int Paddle::getSpeed() const {
    return speed_;
}

// Setter implementation
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Movement logic implementations
void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
}