#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile() : x_(0.0), y_(0.0), velocity_x_(0.0), velocity_y_(0.0) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() {}

/**
 * @brief Move the projectile
 * 
 * This method updates the projectile's position based on its current
 * velocity and direction. The actual implementation depends on game rules.
 */
void Projectile::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Check for collision with other entities
 * 
 * This method determines whether the projectile has collided with
 * another entity (such as a tank). Collision detection logic is
 * implemented within this method.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // For simplicity, assume collision occurs if projectile reaches a certain distance
    // In a real implementation, this would check against tank positions
    const double collision_threshold = 1.0;
    return (x_ * x_ + y_ * y_) <= (collision_threshold * collision_threshold);
}

/**
 * @brief Set the projectile's velocity
 * 
 * @param vx The velocity in x direction
 * @param vy The velocity in y direction
 */
void Projectile::set_velocity(double vx, double vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

/**
 * @brief Get the projectile's current x position
 * 
 * @return double The x position
 */
double Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the projectile's current y position
 * 
 * @return double The y position
 */
double Projectile::get_y() const {
    return y_;
}