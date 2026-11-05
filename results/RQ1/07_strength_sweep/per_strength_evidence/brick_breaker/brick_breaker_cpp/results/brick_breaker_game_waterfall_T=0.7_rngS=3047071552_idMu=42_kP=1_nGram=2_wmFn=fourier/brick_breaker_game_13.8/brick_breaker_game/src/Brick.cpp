/*
 * Brick.cpp
 *
 * Implementation of the Brick class that represents a brick in the Pong game.
 * This file implements the brick's position, size, and state management.
 */

#include "Brick.h"

// Default brick dimensions
constexpr float DEFAULT_BRICK_WIDTH = 80.0f;
constexpr float DEFAULT_BRICK_HEIGHT = 20.0f;

/**
 * Construct a new Brick object with default parameters.
 */
Brick::Brick()
    : x_(0.0f), 
      y_(0.0f), 
      width_(DEFAULT_BRICK_WIDTH), 
      height_(DEFAULT_BRICK_HEIGHT), 
      destroyed_(false) {}

/**
 * Check if the brick has been destroyed.
 *
 * @return true if the brick is destroyed, false otherwise
 */
bool Brick::is_destroyed() const {
    return destroyed_;
}

/**
 * Destroy the brick.
 *
 * Marks the brick as destroyed. Once destroyed, the brick should not be
 * considered as part of the active game elements.
 *
 * @return void
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * Get the current X position of the brick.
 *
 * @return float The X coordinate of the brick
 */
float Brick::get_x() const {
    return x_;
}

/**
 * Get the current Y position of the brick.
 *
 * @return float The Y coordinate of the brick
 */
float Brick::get_y() const {
    return y_;
}

/**
 * Get the width of the brick.
 *
 * @return float The width of the brick
 */
float Brick::get_width() const {
    return width_;
}

/**
 * Get the height of the brick.
 *
 * @return float The height of the brick
 */
float Brick::get_height() const {
    return height_;
}

/**
 * Set the position of the brick.
 *
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}