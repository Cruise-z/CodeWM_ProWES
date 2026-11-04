/*
 * Brick.cpp
 *
 * Implementation of the Brick class which represents a brick entity in the game.
 * It handles the brick's state and destruction logic.
 */

#include "Brick.h"
#include <utility>

/**
 * @brief Construct a new Brick object at the specified position.
 *
 * @param position The x and y coordinates of the brick's position.
 */
Brick::Brick(std::pair<int, int> position) : position_(position), is_alive_(true) {
    // Initialize brick at the specified position with alive status
}

/**
 * @brief Destroy the brick.
 *
 * This method marks the brick as destroyed. After calling this method,
 * isAlive() will return false.
 */
void Brick::destroy() {
    is_alive_ = false;
}

/**
 * @brief Check if the brick is still alive.
 *
 * @return true If the brick has not been destroyed.
 * @return false If the brick has been destroyed.
 */
bool Brick::isAlive() const {
    return is_alive_;
}

/**
 * @brief Get the current position of the brick.
 *
 * @return std::pair<int, int> The x and y coordinates of the brick's position.
 */
std::pair<int, int> Brick::getPosition() const {
    return position_;
}