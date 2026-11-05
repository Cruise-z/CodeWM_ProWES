#include "Tank.h"
#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Tank::Tank(float x, float y)
    : x_(x), y_(y) {
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return std::unique_ptr<Projectile> Pointer to the fired projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_, y_);
}

/**
 * @brief Get the current position of the tank
 * 
 * @return float X-coordinate of the tank
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return float Y-coordinate of the tank
 */
float Tank::get_y() const {
    return y_;
}