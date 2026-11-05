/*
 * Implementation of the Brick class for the Pong game.
 * This file contains the implementation of all Brick member functions.
 */

#include "Brick.h"

/**
 * @brief Construct a new Brick object with default values
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float X position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float Y position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float Width
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float Height
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is intact
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Set the X position of the brick
 * 
 * @param x New X position
 */
void Brick::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the brick
 * 
 * @param y New Y position
 */
void Brick::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New X position
 * @param y New Y position
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 */
void Brick::destroy() {
    destroyed_ = true;
}