/*
 * Ball.cpp
 *
 * Implementation of the Ball class that represents the ball in the Pong game.
 * This file implements the ball's movement and property management.
 */

#include "Ball.h"

/**
 * Construct a new Ball object with default parameters.
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), speed_(1.0f) {}

/**
 * Move the ball according to its current velocity.
 *
 * Updates the ball's position based on its velocity components.
 *
 * @return void
 */
void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

/**
 * Get the current X position of the ball.
 *
 * @return float The X coordinate of the ball
 */
float Ball::getX() const {
    return x_;
}

/**
 * Get the current Y position of the ball.
 *
 * @return float The Y coordinate of the ball
 */
float Ball::getY() const {
    return y_;
}

/**
 * Set the X position of the ball.
 *
 * @param x New X coordinate
 */
void Ball::setX(float x) {
    x_ = x;
}

/**
 * Set the Y position of the ball.
 *
 * @param y New Y coordinate
 */
void Ball::setY(float y) {
    y_ = y;
}

/**
 * Get the velocity in X direction.
 *
 * @return float The X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * Get the velocity in Y direction.
 *
 * @return float The Y velocity
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * Set the velocity in X direction.
 *
 * @param dx New X velocity
 */
void Ball::setDx(float dx) {
    dx_ = dx;
}

/**
 * Set the velocity in Y direction.
 *
 * @param dy New Y velocity
 */
void Ball::setDy(float dy) {
    dy_ = dy;
}

/**
 * Get the speed of the ball.
 *
 * @return float The ball's speed
 */
float Ball::getSpeed() const {
    return speed_;
}

/**
 * Set the speed of the ball.
 *
 * @param speed New speed value
 */
void Ball::setSpeed(float speed) {
    speed_ = speed;
}