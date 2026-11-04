#include "Ball.h"
#include <utility>

Ball::Ball() 
    : position_(std::make_pair(400, 300)),  // Center of screen (assuming 800x600)
      velocity_(std::make_pair(2, -2)) {    // Initial velocity: moving right and up
}

Ball::~Ball() = default;

void Ball::move() {
    position_.first += velocity_.first;
    position_.second += velocity_.second;
}

std::pair<int, int> Ball::getPosition() const {
    return position_;
}

void Ball::setPosition(int x, int y) {
    position_.first = x;
    position_.second = y;
}

std::pair<int, int> Ball::getVelocity() const {
    return velocity_;
}

void Ball::setVelocity(int dx, int dy) {
    velocity_.first = dx;
    velocity_.second = dy;
}

void Ball::reverseHorizontalVelocity() {
    velocity_.first = -velocity_.first;
}

void Ball::reverseVerticalVelocity() {
    velocity_.second = -velocity_.second;
}