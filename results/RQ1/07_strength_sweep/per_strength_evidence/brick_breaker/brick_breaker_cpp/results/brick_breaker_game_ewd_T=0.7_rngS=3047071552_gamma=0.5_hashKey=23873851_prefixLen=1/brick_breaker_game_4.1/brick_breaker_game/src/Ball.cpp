#include "Ball.h"

// Constructor with default values
explicit Ball::Ball(int x, int y, int dx, int dy)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy) {
}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters for ball position
int Ball::get_x() const {
    return x_;
}

int Ball::get_y() const {
    return y_;
}

// Getters for ball velocity
int Ball::get_dx() const {
    return dx_;
}

int Ball::get_dy() const {
    return dy_;
}

// Setters for ball velocity
void Ball::set_dx(int dx) {
    dx_ = dx;
}

void Ball::set_dy(int dy) {
    dy_ = dy;
}