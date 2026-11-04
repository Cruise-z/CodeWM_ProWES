#include "Ball.h"

/**
 * @brief Construct a new Ball object with default parameters
 */
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), width_(10.0f), height_(10.0f) {}

/**
 * @brief Construct a new Ball object with specified initial position and velocity
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Ball::Ball(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy), width_(10.0f), height_(10.0f) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current x coordinate of the ball
 * 
 * @return float The x coordinate
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the ball
 * 
 * @return float The y coordinate
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the x velocity of the ball
 * 
 * @return float The velocity in x direction
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the y velocity of the ball
 * 
 * @return float The velocity in y direction
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param dx New velocity in x direction
 * @param dy New velocity in y direction
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Get the width of the ball
 * 
 * @return float The width of the ball
 */
float Ball::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the ball
 * 
 * @return float The height of the ball
 */
float Ball::getHeight() const {
    return height_;
}