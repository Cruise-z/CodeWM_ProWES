/*
 * Brick.cpp
 *
 * Implementation of the Brick class which represents a brick entity
 * in the Pong game. It handles the brick's state and related properties.
 */

#include "Brick.h"

/**
 * @brief Construct a new Brick object with default position.
 * 
 * Initializes the brick at the origin (0, 0) and marks it as alive.
 */
Brick::Brick() : position_{0.0f, 0.0f}, alive_(true) {
    // Constructor initializes brick at origin and marks it as alive
}

/**
 * @brief Destroy the brick.
 * 
 * Marks the brick as destroyed (dead). Once destroyed, the brick cannot be revived.
 */
void Brick::destroy() {
    alive_ = false;
}

/**
 * @brief Check if the brick is currently alive.
 * 
 * @return true If the brick is alive.
 * @return false If the brick has been destroyed.
 */
bool Brick::isAlive() const {
    return alive_;
}

/**
 * @brief Get the current position of the brick.
 * 
 * @return Position Current position of the brick.
 */
Position Brick::getPosition() const {
    return position_;
}