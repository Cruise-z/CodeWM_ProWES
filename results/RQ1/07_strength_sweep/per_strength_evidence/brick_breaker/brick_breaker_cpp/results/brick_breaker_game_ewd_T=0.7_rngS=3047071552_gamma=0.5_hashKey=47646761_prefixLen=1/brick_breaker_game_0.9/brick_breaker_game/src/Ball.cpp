#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(int x, int y, int dx, int dy, int radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Getter implementations
int Ball::x() const {
    return x_;
}
int Ball::y() const {
    return y_;
}
int Ball::dx() const {
    return dx_;
}
int Ball::dy() const {
    return dy_;
}
int Ball::radius() const {
    return radius_;
}

// Setter implementations
void Ball::set_x(int x) {
    x_ = x;
}
void Ball::set_y(int y) {
    y_ = y;
}
void Ball::set_dx(int dx) {
    dx_ = dx;
}
void Ball::set_dy(int dy) {
    dy_ = dy;
}
void Ball::set_radius(int radius) {
    radius_ = radius;
}

// Move the ball by its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Reverse the horizontal direction
void Ball::reverse_horizontal_direction() {
    dx_ = -dx_;
}

// Reverse the vertical direction
void Ball::reverse_vertical_direction() {
    dy_ = -dy_;
}