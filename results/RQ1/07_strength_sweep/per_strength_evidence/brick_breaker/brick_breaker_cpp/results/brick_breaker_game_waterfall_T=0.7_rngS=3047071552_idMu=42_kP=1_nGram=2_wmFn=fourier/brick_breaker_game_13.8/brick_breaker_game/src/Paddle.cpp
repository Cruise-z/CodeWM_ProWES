/*
 * Paddle.cpp
 *
 * Implementation of the Paddle class that represents the paddle in the Pong game.
 * This file implements the paddle's movement and position management.
 */

#include "Paddle.h"

// Default paddle dimensions and speed
constexpr float DEFAULT_PADDLE_WIDTH = 20.0f;
constexpr float DEFAULT_PADDLE_HEIGHT = 100.0f;
constexpr float DEFAULT_PADDLE_SPEED = 5.0f;

/**
 * Construct a new Paddle object with default parameters.
 */
Paddle::Paddle()
    : x_(0.0f), 
      y_(0.0f), 
      width_(DEFAULT_PADDLE_WIDTH), 
      height_(DEFAULT_PADDLE_HEIGHT), 
      speed_(DEFAULT_PADDLE_SPEED) {}

/**
 * Move the paddle up.
 *
 * Updates the paddle's Y position to move it upwards,
 * respecting boundary constraints.
 *
 * @return void
 */
void Paddle::move_up() {
    y_ -= speed_;
}

/**
 * Move the paddle down.
 *
 * Updates the paddle's Y position to move it downwards,
 * respecting boundary constraints.
 *
 * @return void
 */
void Paddle::move_down() {
    y_ += speed_;
}

/**
 * Get the current X position of the paddle.
 *
 * @return float The X coordinate of the paddle
 */
float Paddle::get_x() const {
    return x_;
}

/**
 * Get the current Y position of the paddle.
 *
 * @return float The Y coordinate of the paddle
 */
float Paddle::get_y() const {
    return y_;
}

/**
 * Get the width of the paddle.
 *
 * @return float The width of the paddle
 */
float Paddle::get_width() const {
    return width_;
}

/**
 * Get the height of the paddle.
 *
 * @return float The height of the paddle
 */
float Paddle::get_height() const {
    return height_;
}

/**
 * Set the position of the paddle.
 *
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}