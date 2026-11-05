#include "Tank.h"

/**
 * @brief Constructs a new Tank instance.
 * 
 * Initializes the tank with a default position of 0.
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Moves the tank by a specified distance.
 * 
 * @param distance The distance to move the tank (can be positive or negative).
 */
void Tank::move(int distance) {
    position_ += distance;
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return The current position of the tank.
 */
int Tank::get_position() const {
    return position_;
}