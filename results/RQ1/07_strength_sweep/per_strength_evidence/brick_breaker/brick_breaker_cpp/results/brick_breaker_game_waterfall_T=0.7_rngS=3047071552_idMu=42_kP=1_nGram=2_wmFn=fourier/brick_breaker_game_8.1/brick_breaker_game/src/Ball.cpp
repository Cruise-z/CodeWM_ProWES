/*
 * Ball.cpp
 *
 * Implementation of the Ball class which represents the game ball.
 * This file handles the ball's position, velocity, and movement logic.
 */

#include "Ball.h"

/**
 * @brief Construct a new Ball object at the specified position with zero velocity.
 *
 * @param x Initial X position
 * @param y Initial Y position
 */
explicit Ball::Ball(float x, float y) : x_(x), y_(y), dx_(0.0f), dy_(0.0f) {}

/**
 * @brief Construct a new Ball object at the specified position with specified velocity.
 *
 * @param x Initial X position
 * @param y Initial Y position
 * @param dx Velocity in X direction
 * @param dy Velocity in Y direction
 */
Ball::Ball(float x, float y, float dx, float dy) : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Move the ball according to its current velocity.
 *
 * Updates the ball's position based on its velocity.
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
 * @brief Get the X velocity of the ball.
 *
 * @return float X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the Y velocity of the ball.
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
 * @brief Set the X velocity of the ball.
 *
 * @param dx New X velocity
 */
void Ball::setDx(float dx) {
    dx_ = dx;
}

/**
 * @brief Set the Y velocity of the ball.
 *
 * @param dy New Y velocity
 */
void Ball::setDy(float dy) {
    dy_ = dy;
}