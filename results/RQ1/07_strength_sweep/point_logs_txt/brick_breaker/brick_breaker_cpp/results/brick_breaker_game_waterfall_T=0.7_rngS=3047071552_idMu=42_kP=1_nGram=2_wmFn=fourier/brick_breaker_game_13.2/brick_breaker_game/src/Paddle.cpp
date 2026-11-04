/*
 * Paddle.cpp
 *
 * Implementation of the Paddle class that represents the paddle in the Pong game.
 * This file contains the state and behavior of the paddle, including its position,
 * size, and movement logic.
 */

#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters.
 *
 * Initializes the paddle with starting position at (0, 0), default dimensions,
 * and a default speed of 5.0f.
 */
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(10.0f), height_(50.0f), speed_(5.0f) {}

/**
 * @brief Move the paddle up.
 *
 * Updates the paddle's position by moving it upwards.
 */
void Paddle::moveUp() {
    y_ -= speed_;
}

/**
 * @brief Move the paddle down.
 *
 * Updates the paddle's position by moving it downwards.
 */
void Paddle::moveDown() {
    y_ += speed_;
}

/**
 * @brief Get the current X position of the paddle.
 *
 * @return float The X coordinate of the paddle
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle.
 *
 * @return float The Y coordinate of the paddle
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle.
 *
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle.
 *
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the X position of the paddle.
 *
 * @param x The new X coordinate
 */
void Paddle::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the paddle.
 *
 * @param y The new Y coordinate
 */
void Paddle::setY(float y) {
    y_ = y;
}

/**
 * @brief Reset the paddle to its initial position.
 */
void Paddle::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
}