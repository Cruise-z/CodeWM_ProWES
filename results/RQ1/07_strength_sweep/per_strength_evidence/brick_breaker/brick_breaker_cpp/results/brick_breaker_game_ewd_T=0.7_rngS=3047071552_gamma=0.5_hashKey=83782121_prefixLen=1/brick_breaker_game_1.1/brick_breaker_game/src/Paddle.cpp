#include "Paddle.h"
#include <algorithm>

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), 
      velocity_x_(0.0f), max_velocity_x_(5.0f) {}

void Paddle::move() {
    updatePosition();
}

void Paddle::updatePosition() {
    x_ += velocity_x_;
    
    // Keep paddle within screen bounds
    x_ = std::max(0.0f, std::min(x_, 800.0f - width_));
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