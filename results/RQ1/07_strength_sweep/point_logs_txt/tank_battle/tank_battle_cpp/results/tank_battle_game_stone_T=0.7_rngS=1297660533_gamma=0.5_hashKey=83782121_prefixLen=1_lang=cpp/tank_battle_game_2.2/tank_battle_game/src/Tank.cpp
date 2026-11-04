#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Constructs a new Tank object
 * 
 * Initializes the tank with default properties such as position,
 * direction, and speed.
 */
Tank::Tank() 
    : x_position_(0),
      y_position_(0),
      direction_(0),
      speed_(5) {
}

/**
 * @brief Moves the tank in the current direction
 * 
 * Updates the tank's position based on its current direction and speed.
 * This method should be called regularly during the game loop to
 * simulate continuous movement.
 */
void Tank::move() {
    // Simple movement logic - in a real game this would be more complex
    // For now, we just increment the position based on direction and speed
    x_position_ += speed_ * cos(direction_ * M_PI / 180.0);
    y_position_ += speed_ * sin(direction_ * M_PI / 180.0);
}

/**
 * @brief Fires a projectile from the tank
 * 
 * Creates and returns a new projectile object that originates from
 * the tank's current position and direction. The caller is responsible
 * for managing the lifetime of the returned projectile.
 * 
 * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create a new projectile at the tank's current position and direction
    auto projectile = std::make_unique<Projectile>();
    // In a more complete implementation, we would set the projectile's 
    // initial position and direction to match the tank's current state
    return projectile;
}

/**
 * @brief Gets the tank's X position
 * 
 * @return int The X coordinate of the tank's position
 */
int Tank::get_x_position() const {
    return x_position_;
}

/**
 * @brief Gets the tank's Y position
 * 
 * @return int The Y coordinate of the tank's position
 */
int Tank::get_y_position() const {
    return y_position_;
}