#include "Ball.h"
#include <utility>

// Constructor implementation
Ball::Ball()
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

// Move the ball by its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the current position of the ball
std::pair<float, float> Ball::getPosition() const {
    return std::make_pair(x_, y_);
}

// Get the current velocity of the ball
std::pair<float, float> Ball::getVelocity() const {
    return std::make_pair(dx_, dy_);
}