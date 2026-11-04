#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by updating its position
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Get the current x position of the ball
int Ball::get_x() const {
    return x_;
}

// Get the current y position of the ball
int Ball::get_y() const {
    return y_;
}

// Get the horizontal velocity of the ball
int Ball::get_dx() const {
    return dx_;
}

// Get the vertical velocity of the ball
int Ball::get_dy() const {
    return dy_;
}