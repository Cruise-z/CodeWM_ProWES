#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(double x, double y, double width, double height, double velocity)
    : x_(x), y_(y), width_(width), height_(height), velocity_(velocity) {}

// Getters
double Paddle::getX() const {
    return x_;
}

double Paddle::getY() const {
    return y_;
}

double Paddle::getWidth() const {
    return width_;
}

double Paddle::getHeight() const {
    return height_;
}

double Paddle::getVelocity() const {
    return velocity_;
}

// Setters
void Paddle::setX(double x) {
    x_ = x;
}

void Paddle::setY(double y) {
    y_ = y;
}

void Paddle::setWidth(double width) {
    width_ = width;
}

void Paddle::setHeight(double height) {
    height_ = height;
}

void Paddle::setVelocity(double velocity) {
    velocity_ = velocity;
}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= velocity_;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += velocity_;
}

// Reset the paddle to its initial position
void Paddle::reset() {
    // Reset to initial position (centered horizontally, at bottom)
    x_ = 350.0;
    y_ = 550.0;
}