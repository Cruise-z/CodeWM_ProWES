#include "Ball.h"

/**
 * @brief Construct a new Ball object with default values
 */
Ball::Ball()
    : x_position(0),
      y_position(0),
      x_velocity(0),
      y_velocity(0) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity
 */
void Ball::move() {
    x_position += x_velocity;
    y_position += y_velocity;
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return int The X coordinate
 */
int Ball::getPositionX() const {
    return x_position;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return int The Y coordinate
 */
int Ball::getPositionY() const {
    return y_position;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(int x, int y) {
    x_position = x;
    y_position = y;
}

/**
 * @brief Get the X velocity of the ball
 * 
 * @return int The velocity along X axis
 */
int Ball::getVelocityX() const {
    return x_velocity;
}

/**
 * @brief Get the Y velocity of the ball
 * 
 * @return int The velocity along Y axis
 */
int Ball::getVelocityY() const {
    return y_velocity;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param x_velocity New velocity along X axis
 * @param y_velocity New velocity along Y axis
 */
void Ball::setVelocity(int x_velocity, int y_velocity) {
    this->x_velocity = x_velocity;
    this->y_velocity = y_velocity;
}