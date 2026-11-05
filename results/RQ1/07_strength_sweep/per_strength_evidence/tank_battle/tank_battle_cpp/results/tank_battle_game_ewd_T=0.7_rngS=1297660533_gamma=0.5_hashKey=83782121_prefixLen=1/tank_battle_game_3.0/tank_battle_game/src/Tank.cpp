#include "Tank.h"

/**
 * @brief Constructs a new Tank object
 * 
 * Initializes the tank with default position and state.
 */
Tank::Tank() : x_(0), y_(0), direction_(0) {}

/**
 * @brief Moves the tank
 * 
 * Updates the tank's position based on its current direction
 * and movement speed.
 */
void Tank::move() {
    // Simple movement logic - in a real game this would be more complex
    // For now, we just increment the position based on direction
    // Assume movement speed of 1 unit per move
    switch (direction_) {
        case 0:  // North
            y_++;
            break;
        case 90: // East
            x_++;
            break;
        case 180: // South
            y_--;
            break;
        case 270: // West
            x_--;
            break;
        default:
            // For other directions, move diagonally
            x_ += (direction_ > 0 && direction_ < 180) ? 1 : -1;
            y_ += (direction_ > 90 && direction_ < 270) ? 1 : -1;
            break;
    }
}

/**
 * @brief Fires a projectile
 * 
 * Creates and launches a projectile from the tank's current position
 * in the tank's current direction.
 */
void Tank::fire() {
    // In a more complete implementation, this would create a projectile
    // and set its initial position and direction based on the tank's state
    // For this exercise, we just ensure the method exists and does nothing
    // The actual projectile creation and management is handled by GameEngine
}