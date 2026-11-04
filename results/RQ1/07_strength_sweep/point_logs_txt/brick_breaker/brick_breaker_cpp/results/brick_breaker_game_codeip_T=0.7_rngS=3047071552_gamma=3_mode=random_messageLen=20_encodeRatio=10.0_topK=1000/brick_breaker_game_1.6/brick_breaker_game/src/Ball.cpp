#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball at the center of the screen with zero velocity
 */
Ball::Ball()
    : x_(400),      // Default center X position
      y_(300),      // Default center Y position
      dx_(0),       // Default zero horizontal velocity
      dy_(0) {      // Default zero vertical velocity
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return int The X coordinate
 */
int Ball::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return int The Y coordinate
 */
int Ball::getPositionY() const {
    return y_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Reverse the horizontal direction of the ball
 * 
 * Changes the sign of the X velocity
 */
void Ball::reverseDX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the vertical direction of the ball
 * 
 * Changes the sign of the Y velocity
 */
void Ball::reverseDY() {
    dy_ = -dy_;
}