#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(double x, double y, double width, double height, double speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += speed_;
}

// Set the position of the paddle
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

// Set the size of the paddle
void Paddle::setSize(double width, double height) {
    width_ = width;
    height_ = height;
}

// Set the speed of the paddle
void Paddle::setSpeed(double speed) {
    speed_ = speed;
}

// Get the x coordinate of the paddle
double Paddle::getX() const {
    return x_;
}

// Get the y coordinate of the paddle
double Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
double Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
double Paddle::getHeight() const {
    return height_;
}

// Get the speed of the paddle
double Paddle::getSpeed() const {
    return speed_;
}