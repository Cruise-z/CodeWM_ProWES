#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(float x, float y)
    : x_(x), y_(y) {
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank by specified deltas
 * 
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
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
 * @brief Get the current x coordinate of the tank
 * 
 * @return float Current x coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return float Current y coordinate
 */
float Tank::get_y() const {
    return y_;
}