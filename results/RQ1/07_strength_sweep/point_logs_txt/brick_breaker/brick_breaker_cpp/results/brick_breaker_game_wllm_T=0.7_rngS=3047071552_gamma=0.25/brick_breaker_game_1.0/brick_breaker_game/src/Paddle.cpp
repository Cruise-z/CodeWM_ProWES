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
void Paddle::setX(int x) {
    x_ = x;
}

void Paddle::setY(int y) {
    y_ = y;
}

void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Movement logic implementation
void Paddle::moveLeft() {
    x_ -= 10; // Move left by 10 pixels
}

void Paddle::moveRight(int screenWidth) {
    // Ensure paddle doesn't move beyond right edge of screen
    if (x_ + width_ < screenWidth) {
        x_ += 10; // Move right by 10 pixels
    }
}