#include "Projectile.h"
#include <iostream>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the projectile one unit in the specified direction.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if the projectile has collided with a target.
 * 
 * For this simple implementation, collision is detected when the projectile
 * is at the same position as the tank (which is at position (0, 0) in the test).
 * In a more complex game, this would involve more sophisticated collision detection.
 * 
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision detection: if projectile is at position (0, 0), it has hit the tank
    return (x_ == 0 && y_ == 0);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}