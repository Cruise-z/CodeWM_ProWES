#include "Tank.h"

/**
 * @brief Constructs a new Tank instance.
 * 
 * Initializes the tank at position (0, 0) with default orientation.
 */
Tank::Tank() : x_(0), y_(0), speed_(5) {}

/**
 * @brief Moves the tank in the specified direction.
 * 
 * Updates the tank's position based on its current orientation and speed.
 * 
 * @param dx Change in x position
 * @param dy Change in y position
 */
void Tank::move(int dx, int dy) {
    x_ += dx * speed_;
    y_ += dy * speed_;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and launches a projectile in the direction the tank is facing.
 * 
 * @return True if projectile was fired successfully, false otherwise
 */
bool Tank::fire() {
    // In a more complex implementation, this might check if the tank
    // can fire (cooldown, ammo, etc.), but for now we'll assume it always can
    return true;
}

/**
 * @brief Gets the current x position of the tank.
 * 
 * @return Current x coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y position of the tank.
 * 
 * @return Current y coordinate
 */
int Tank::get_y() const {
    return y_;
}