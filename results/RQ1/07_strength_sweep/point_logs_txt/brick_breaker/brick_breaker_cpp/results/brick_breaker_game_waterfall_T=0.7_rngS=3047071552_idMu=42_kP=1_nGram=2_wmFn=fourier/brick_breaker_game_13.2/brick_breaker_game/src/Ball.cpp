/*
 * Ball.cpp
 *
 * Implementation of the Ball class that represents the ball in the Pong game.
 * This file contains the state and behavior of the ball, including its position,
 * velocity, and movement logic.
 */

#include "Ball.h"

/**
 * @brief Construct a new Ball object with default parameters.
 *
 * Initializes the ball with starting position at (0, 0), zero velocity,
 * and a default speed of 2.0f.
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), speed_(2.0f) {}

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
 * @return float The X coordinate of the ball
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball.
 *
 * @return float The Y coordinate of the ball
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Set the X position of the ball.
 *
 * @param x The new X coordinate
 */
void Ball::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the ball.
 *
 * @param y The new Y coordinate
 */
void Ball::setY(float y) {
    y_ = y;
}

/**
 * @brief Get the velocity in X direction.
 *
 * @return float The X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the velocity in Y direction.
 *
 * @return float The Y velocity
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Set the velocity in X direction.
 *
 * @param dx The new X velocity
 */
void Ball::setDx(float dx) {
    dx_ = dx;
}

/**
 * @brief Set the velocity in Y direction.
 *
 * @param dy The new Y velocity
 */
void Ball::setDy(float dy) {
    dy_ = dy;
}

/**
 * @brief Reset the ball to its initial position and velocity.
 */
void Ball::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    dx_ = 0.0f;
    dy_ = 0.0f;
}