#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y) {
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @param target_x The target x-coordinate for the projectile
 * @param target_y The target y-coordinate for the projectile
 * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire(int target_x, int target_y) {
    return std::make_unique<Projectile>(x_, y_, target_x, target_y);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int The x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int The y-coordinate
 */
int Tank::get_y() const {
    return y_;
}