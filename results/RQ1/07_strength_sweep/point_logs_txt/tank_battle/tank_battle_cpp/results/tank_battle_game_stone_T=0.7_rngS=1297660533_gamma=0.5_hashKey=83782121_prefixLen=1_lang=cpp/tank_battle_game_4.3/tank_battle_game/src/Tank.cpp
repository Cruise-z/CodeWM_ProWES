#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x)
    , y_(y) {
}

/**
 * @brief Moves the tank one unit to the right
 * 
 * Updates the tank's position by moving it one unit horizontally
 * to the right.
 */
void Tank::move() {
    x_ += 1;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * Creates and returns a new projectile at the current tank position.
 * The caller is responsible for managing the lifetime of the returned
 * projectile pointer.
 * 
 * @return Pointer to the newly fired projectile
 */
Projectile* Tank::fire() {
    return new Projectile(x_, y_);
}

/**
 * @brief Gets the current x-coordinate of the tank
 * 
 * @return Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank
 * 
 * @return Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}