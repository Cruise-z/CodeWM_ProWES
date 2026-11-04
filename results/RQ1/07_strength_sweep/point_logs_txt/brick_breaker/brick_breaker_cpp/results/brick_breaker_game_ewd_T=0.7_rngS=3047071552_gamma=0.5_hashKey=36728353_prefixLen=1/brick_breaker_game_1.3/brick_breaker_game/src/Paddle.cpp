#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += speed_;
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

int Paddle::getSpeed() const {
    return speed_;
}

// Setters
void Paddle::setX(int x) {
    x_ = x;
}

void Paddle::setY(int y) {
    y_ = y;
}

void Paddle::setWidth(int width) {
    width_ = width;
}

void Paddle::setHeight(int height) {
    height_ = height;
}

void Paddle::setSpeed(int speed) {
    speed_ = speed;
}

// Reset paddle to center position
void Paddle::reset() {
    x_ = 350;  // Center of screen (assuming 800px width and paddle width 100px)
    y_ = 580;  // Bottom of screen (assuming 600px height and paddle height 20px)
}