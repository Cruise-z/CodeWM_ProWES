#include "Tank.h"

/**
 * @brief Constructs a new Tank instance.
 * 
 * Initializes the tank at position 0.
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Moves the tank forward.
 * 
 * Increases the tank's position by 1 unit.
 */
void Tank::move() {
    position_ += 1;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and launches a projectile from the current tank position.
 * 
 * @return The position where the projectile was fired from.
 */
int Tank::fire() {
    return position_;
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return The x-coordinate position of the tank.
 */
int Tank::get_position() const {
    return position_;
}