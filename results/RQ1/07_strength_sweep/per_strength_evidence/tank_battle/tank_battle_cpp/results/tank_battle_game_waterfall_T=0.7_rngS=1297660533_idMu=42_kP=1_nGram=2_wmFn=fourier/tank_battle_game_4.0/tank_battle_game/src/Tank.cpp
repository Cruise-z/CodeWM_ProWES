#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y)
    : x_(x),
      y_(y) {
}

/**
 * @brief Move the tank to a new position
 * 
 * @param new_x New x coordinate
 * @param new_y New y coordinate
 */
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(x_, y_);
}