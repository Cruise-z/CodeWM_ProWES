#include "Paddle.h"
#include <cmath>

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), 
      velocity_x_(0.0f), max_velocity_x_(5.0f) {}

void Paddle::move() {
    updatePosition();
}

void Paddle::updatePosition() {
    x_ += velocity_x_;
    
    // Simple boundary checking - don't let paddle go off screen
    // Assuming screen width is 800 pixels for this example
    const float screen_width = 800.0f;
    if (x_ < 0) {
        x_ = 0;
    } else if (x_ + width_ > screen_width) {
        x_ = screen_width - width_;
    }
}

float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::setVelocity(float vx) {
    velocity_x_ = vx;
}

void Paddle::setMaxVelocity(float max_vx) {
    max_velocity_x_ = max_vx;
}

void Paddle::moveLeft() {
    velocity_x_ = -max_velocity_x_;
}

void Paddle::moveRight() {
    velocity_x_ = max_velocity_x_;
}

void Paddle::stop() {
    velocity_x_ = 0.0f;
}