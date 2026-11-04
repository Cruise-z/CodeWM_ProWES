#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @param start_x The starting x coordinate of the projectile
 * @param start_y The starting y coordinate of the projectile
 * @param target_x The target x coordinate
 * @param target_y The target y coordinate
 * @return Projectile The fired projectile
 */
Projectile Tank::fire(int start_x, int start_y, int target_x, int target_y) {
    return Projectile(start_x, start_y, target_x, target_y);
}