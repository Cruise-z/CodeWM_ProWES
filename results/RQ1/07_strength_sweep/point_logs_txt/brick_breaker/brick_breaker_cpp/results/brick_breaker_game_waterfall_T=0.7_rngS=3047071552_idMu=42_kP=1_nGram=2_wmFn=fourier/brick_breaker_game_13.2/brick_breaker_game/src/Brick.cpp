/*
 * Brick.cpp
 *
 * Implementation of the Brick class that represents a brick in the Pong game.
 * This file contains the state and behavior of a brick, including its position,
 * dimensions, and destruction status.
 */

#include "Brick.h"

/**
 * @brief Construct a new Brick object with default parameters.
 *
 * Initializes the brick with starting position at (0, 0), default dimensions,
 * and an undestroyed state.
 */
Brick::Brick() : x_(0.0f), y_(0.0f), width_(20.0f), height_(10.0f), destroyed_(false) {}

/**
 * @brief Destroy the brick.
 *
 * Marks the brick as destroyed. Once destroyed, the brick should not be
 * rendered or considered in collision detection.
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Check if the brick is destroyed.
 *
 * @return true if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Get the current X position of the brick.
 *
 * @return float The X coordinate of the brick
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick.
 *
 * @return float The Y coordinate of the brick
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick.
 *
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick.
 *
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Set the X position of the brick.
 *
 * @param x The new X coordinate
 */
void Brick::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the brick.
 *
 * @param y The new Y coordinate
 */
void Brick::setY(float y) {
    y_ = y;
}

/**
 * @brief Reset the brick to its initial state.
 *
 * Restores the brick to an undestroyed state at its initial position.
 */
void Brick::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    destroyed_ = false;
}