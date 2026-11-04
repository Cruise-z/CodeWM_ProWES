#include "Ball.h"
#include <utility>

// Default constructor initializes ball at center with zero velocity
Ball::Ball() : position_(std::make_pair(0, 0)), velocity_(std::make_pair(0, 0)) {}

// Move the ball by adding its velocity to its current position
void Ball::move() {
    position_.first += velocity_.first;
    position_.second += velocity_.second;
}

// Set the ball's position
void Ball::setPosition(int x, int y) {
    position_ = std::make_pair(x, y);
}

// Set the ball's velocity
void Ball::setVelocity(int dx, int dy) {
    velocity_ = std::make_pair(dx, dy);
}

// Get the ball's current position
std::pair<int, int> Ball::getPosition() const {
    return position_;
}

// Get the ball's current velocity
std::pair<int, int> Ball::getVelocity() const {
    return velocity_;
}