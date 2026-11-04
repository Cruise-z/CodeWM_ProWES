#include "Ball.h"

Ball::Ball()
    : x_(400),      // Center of screen (assuming 800px wide)
      y_(300),      // Center of screen (assuming 600px high)
      dx_(2),       // Horizontal velocity
      dy_(2) {      // Vertical velocity
}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

int Ball::getPositionX() const {
    return x_;
}

int Ball::getPositionY() const {
    return y_;
}

void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

void Ball::reverseDirectionX() {
    dx_ = -dx_;
}

void Ball::reverseDirectionY() {
    dy_ = -dy_;
}