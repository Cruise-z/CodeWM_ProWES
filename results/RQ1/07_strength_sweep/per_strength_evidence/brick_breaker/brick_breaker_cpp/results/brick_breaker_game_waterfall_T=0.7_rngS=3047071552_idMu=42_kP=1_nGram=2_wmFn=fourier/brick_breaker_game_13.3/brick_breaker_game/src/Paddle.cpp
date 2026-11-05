/*
 * Paddle.cpp
 *
 * Implementation of the Paddle class that represents the paddle in the Pong game.
 * This file implements the paddle's movement and property management.
 */

#include "Paddle.h"

/**
 * Construct a new Paddle object with default parameters.
 */
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(10.0f), height_(100.0f), speed_(5.0f) {}

/**
 * Move the paddle up or down based on input.
 *
 * Updates the paddle's Y position based on its speed and direction.
 *
 * @param direction Direction of movement: positive for up, negative for down
 * @return void
 */
void Paddle::move(float direction) {
    y_ += direction * speed_;
}

/**
 * Get the current X position of the paddle.
 *
 * @return float The X coordinate of the paddle
 */
float Paddle::getX() const {
    return x_;
}

/**
 * Get the current Y position of the paddle.
 *
 * @return float The Y coordinate of the paddle
 */
float Paddle::getY() const {
    return y_;
}

/**
 * Get the width of the paddle.
 *
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * Get the height of the paddle.
 *
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * Set the X position of the paddle.
 *
 * @param x New X coordinate
 */
void Paddle::setX(float x) {
    x_ = x;
}

/**
 * Set the Y position of the paddle.
 *
 * @param y New Y coordinate
 */
void Paddle::setY(float y) {
    y_ = y;
}

/**
 * Set the width of the paddle.
 *
 * @param width New width value
 */
void Paddle::setWidth(float width) {
    width_ = width;
}

/**
 * Set the height of the paddle.
 *
 * @param height New height value
 */
void Paddle::setHeight(float height) {
    height_ = height;
}

/**
 * Set the speed of the paddle.
 *
 * @param speed New speed value
 */
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}