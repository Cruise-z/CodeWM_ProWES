/*
 * Brick.cpp
 *
 * Implementation of the Brick class that represents a brick in the Pong game.
 * This file implements the brick's state management and property handling.
 */

#include "Brick.h"

/**
 * Construct a new Brick object with default parameters.
 */
Brick::Brick() : x_(0.0f), y_(0.0f), width_(20.0f), height_(20.0f), destroyed_(false) {}

/**
 * Destroy the brick.
 *
 * Marks the brick as destroyed. After this call, the brick should be
 * considered as no longer present in the game.
 *
 * @return void
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * Check if the brick has been destroyed.
 *
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * Get the current X position of the brick.
 *
 * @return float The X coordinate of the brick
 */
float Brick::getX() const {
    return x_;
}

/**
 * Get the current Y position of the brick.
 *
 * @return float The Y coordinate of the brick
 */
float Brick::getY() const {
    return y_;
}

/**
 * Get the width of the brick.
 *
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * Get the height of the brick.
 *
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * Set the X position of the brick.
 *
 * @param x New X coordinate
 */
void Brick::setX(float x) {
    x_ = x;
}

/**
 * Set the Y position of the brick.
 *
 * @param y New Y coordinate
 */
void Brick::setY(float y) {
    y_ = y;
}

/**
 * Set the width of the brick.
 *
 * @param width New width value
 */
void Brick::setWidth(float width) {
    width_ = width;
}

/**
 * Set the height of the brick.
 *
 * @param height New height value
 */
void Brick::setHeight(float height) {
    height_ = height;
}