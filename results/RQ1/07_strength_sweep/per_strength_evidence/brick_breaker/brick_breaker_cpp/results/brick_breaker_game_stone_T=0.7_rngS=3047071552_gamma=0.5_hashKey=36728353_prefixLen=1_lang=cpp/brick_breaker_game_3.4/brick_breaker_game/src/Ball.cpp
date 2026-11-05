#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball at the center of the screen with zero velocity
 */
Ball::Ball()
    : x_(400.0f),      // Center of screen (assuming 800x600)
      y_(300.0f),      // Center of screen (assuming 800x600)
      vx_(0.0f),       // No initial velocity
      vy_(0.0f) {}     // No initial velocity

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball based on its current velocity
 * 
 * Updates the ball's position according to its velocity vector
 * 
 * @return bool True if movement was successful, false otherwise
 */
bool Ball::move() {
    x_ += vx_;
    y_ += vy_;
    return true;
}

/**
 * @brief Get the current x position of the ball
 * 
 * @return float The x coordinate of the ball's position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the ball
 * 
 * @return float The y coordinate of the ball's position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the current x velocity of the ball
 * 
 * @return float The x component of the ball's velocity
 */
float Ball::getVelocityX() const {
    return vx_;
}

/**
 * @brief Get the current y velocity of the ball
 * 
 * @return float The y component of the ball's velocity
 */
float Ball::getVelocityY() const {
    return vy_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param vx The new x velocity
 * @param vy The new y velocity
 */
void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

/**
 * @brief Reverse the x velocity of the ball
 * 
 * Used for wall or paddle bounces
 */
void Ball::reverseXVelocity() {
    vx_ = -vx_;
}

/**
 * @brief Reverse the y velocity of the ball
 * 
 * Used for wall or paddle bounces
 */
void Ball::reverseYVelocity() {
    vy_ = -vy_;
}