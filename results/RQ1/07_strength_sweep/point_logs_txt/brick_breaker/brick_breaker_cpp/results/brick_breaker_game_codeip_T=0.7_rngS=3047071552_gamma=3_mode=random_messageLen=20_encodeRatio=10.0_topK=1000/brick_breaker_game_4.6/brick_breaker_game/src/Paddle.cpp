#include "Paddle.h"
#include <algorithm>

Paddle::Paddle() 
    : x_(300.0),  // Default center position
      y_(500.0),  // Default bottom position
      width_(100.0),
      height_(20.0),
      velocity_x_(5.0) {}  // Default movement speed

void Paddle::move() {
    // In a real implementation, this would respond to input
    // For now, we'll just keep it stationary
    // In a full game, this would be updated based on user input
}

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

double Paddle::getVelocityX() const {
    return velocity_x_;
}

void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

void Paddle::setVelocity(double vx) {
    velocity_x_ = vx;
}

void Paddle::reset() {
    x_ = 300.0;
    y_ = 500.0;
    velocity_x_ = 5.0;
}