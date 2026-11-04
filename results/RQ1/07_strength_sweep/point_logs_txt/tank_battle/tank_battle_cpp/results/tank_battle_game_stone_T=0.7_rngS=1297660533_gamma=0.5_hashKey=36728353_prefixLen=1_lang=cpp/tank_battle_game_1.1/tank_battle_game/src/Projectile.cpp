#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param vel_x Velocity in x direction
 * @param vel_y Velocity in y direction
 */
Projectile::Projectile(int x, int y, int vel_x, int vel_y)
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y), collided_(false) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its velocity
 */
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

/**
 * @brief Check if the projectile has collided with a target
 * 
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision detection: if projectile reaches a certain distance,
    // consider it as collided. In a real game, this would be more complex
    // such as checking against tank positions or boundaries
    if (x_ > 200 || y_ > 200) {
        collided_ = true;
    }
    return collided_;
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return Current x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return Current y coordinate
 */
int Projectile::get_y() const {
    return y_;
}