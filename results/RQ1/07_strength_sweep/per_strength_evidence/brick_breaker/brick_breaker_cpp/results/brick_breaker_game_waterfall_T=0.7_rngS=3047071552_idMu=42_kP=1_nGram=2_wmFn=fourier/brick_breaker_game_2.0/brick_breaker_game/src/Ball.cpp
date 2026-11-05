#include "Ball.h"

/// @brief Construct a new Ball object
/// @param x Initial X coordinate
/// @param y Initial Y coordinate
/// @param dx Horizontal speed
/// @param dy Vertical speed
Ball::Ball(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/// @brief Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/// @brief Get the current X coordinate
/// @return X coordinate
int Ball::getX() const {
    return x_;
}

/// @brief Get the current Y coordinate
/// @return Y coordinate
int Ball::getY() const {
    return y_;
}