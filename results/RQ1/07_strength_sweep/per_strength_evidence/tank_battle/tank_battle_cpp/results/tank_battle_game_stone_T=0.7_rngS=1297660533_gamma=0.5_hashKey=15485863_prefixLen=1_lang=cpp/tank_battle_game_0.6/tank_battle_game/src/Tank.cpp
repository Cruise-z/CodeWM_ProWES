#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank.
 * @param y The initial y-coordinate of the tank.
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank to a new position.
 * 
 * @param new_x The new x-coordinate.
 * @param new_y The new y-coordinate.
 */
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Fires a projectile from the tank's current position.
 * 
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::fire() {
    return new Projectile(x_, y_);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate.
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate.
 */
int Tank::get_y() const {
    return y_;
}