/*
 * Ball.cpp
 *
 * Implementation of the Ball class that represents the ball in the Pong game.
 * This file implements the ball's movement and position management.
 */

#include "Ball.h"

/**
 * Construct a new Ball object with default parameters.
 */
Ball::Ball() : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f), speed_(1.0f) {}

/**
 * Move the ball according to its current velocity.
 *
 * Updates the ball's position based on its velocity.
 *
 * @return void
 */
void Ball::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * Get the current X position of the ball.
 *
 * @return float The X coordinate of the ball
 */
float Ball::get_x() const {
    return x_;
}

/**
 * Get the current Y position of the ball.
 *
 * @return float The Y coordinate of the ball
 */
float Ball::get_y() const {
    return y_;
}

/**
 * Set the position of the ball.
 *
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * Set the velocity of the ball.
 *
 * @param vx New velocity in X direction
 * @param vy New velocity in Y direction
 */
void Ball::set_velocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

/**
 * Reverse the X velocity of the ball.
 *
 * Used when the ball hits a wall or paddle.
 *
 * @return void
 */
void Ball::reverse_x_velocity() {
    vx_ = -vx_;
}

/**
 * Reverse the Y velocity of the ball.
 *
 * Used when the ball hits a wall or paddle.
 *
 * @return void
 */
void Ball::reverse_y_velocity() {
    vy_ = -vy_;
}