#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Horizontal velocity
 * @param dy Vertical velocity
 * @param width Width of the ball (default: 10)
 * @param height Height of the ball (default: 10)
 */
Ball::Ball(int x, int y, int dx, int dy, int width, int height)
    : x_(x), y_(y), dx_(dx), dy_(dy), width_(width), height_(height) {}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current x coordinate
 * 
 * @return int The x coordinate of the ball's center
 */
int Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return int The y coordinate of the ball's center
 */
int Ball::getY() const {
    return y_;
}

/**
 * @brief Get the width of the ball
 * 
 * @return int The width of the ball
 */
int Ball::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the ball
 * 
 * @return int The height of the ball
 */
int Ball::getHeight() const {
    return height_;
}

/**
 * @brief Get the horizontal velocity
 * 
 * @return int The horizontal velocity
 */
int Ball::getDX() const {
    return dx_;
}

/**
 * @brief Get the vertical velocity
 * 
 * @return int The vertical velocity
 */
int Ball::getDY() const {
    return dy_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param dx New horizontal velocity
 * @param dy New vertical velocity
 */
void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Reverse the horizontal velocity
 * 
 * This is typically used when the ball hits a wall or paddle.
 */
void Ball::reverseDX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the vertical velocity
 * 
 * This is typically used when the ball hits a wall or the ceiling.
 */
void Ball::reverseDY() {
    dy_ = -dy_;
}