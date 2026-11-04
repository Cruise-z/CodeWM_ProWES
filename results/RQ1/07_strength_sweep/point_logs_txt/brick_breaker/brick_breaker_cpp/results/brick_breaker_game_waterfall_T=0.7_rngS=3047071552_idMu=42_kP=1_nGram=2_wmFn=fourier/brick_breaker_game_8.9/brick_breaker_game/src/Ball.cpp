/*
 * Ball.cpp
 *
 * Implementation file for the Ball class which represents the game ball.
 * This file contains the ball's position, velocity, and movement logic.
 */

#include "Ball.h"

/**
 * @brief Construct a new Ball object with default position and velocity.
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(1.0f), dy_(1.0f) {}

/**
 * @brief Construct a new Ball object with specified position and velocity.
 *
 * @param x Initial X position
 * @param y Initial Y position
 * @param dx Initial velocity in X direction
 * @param dy Initial velocity in Y direction
 */
Ball::Ball(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Move the ball according to its velocity.
 *
 * Updates the ball's position based on its current velocity.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current X position of the ball.
 *
 * @return float X position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball.
 *
 * @return float Y position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the velocity in X direction.
 *
 * @return float X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the velocity in Y direction.
 *
 * @return float Y velocity
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Set the X position of the ball.
 *
 * @param x New X position
 */
void Ball::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the ball.
 *
 * @param y New Y position
 */
void Ball::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the velocity in X direction.
 *
 * @param dx New X velocity
 */
void Ball::setDx(float dx) {
    dx_ = dx;
}

/**
 * @brief Set the velocity in Y direction.
 *
 * @param dy New Y velocity
 */
void Ball::setDy(float dy) {
    dy_ = dy;
}