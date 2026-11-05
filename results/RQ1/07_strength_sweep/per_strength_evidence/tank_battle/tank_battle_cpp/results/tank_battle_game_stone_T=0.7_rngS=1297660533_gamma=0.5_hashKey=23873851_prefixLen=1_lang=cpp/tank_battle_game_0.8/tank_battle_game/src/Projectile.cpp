#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Constructs a new Projectile instance.
 * 
 * @param start_x The initial x-coordinate of the projectile
 * @param start_y The initial y-coordinate of the projectile
 * @param target_x The target x-coordinate for the projectile
 * @param target_y The target y-coordinate for the projectile
 */
Projectile::Projectile(float start_x, float start_y, float target_x, float target_y)
    : x_(start_x),
      y_(start_y),
      target_x_(target_x),
      target_y_(target_y),
      speed_(5.0f) {
    // Calculate the distance to target
    distance_ = std::sqrt(std::pow(target_x_ - x_, 2) + std::pow(target_y_ - y_, 2));
    
    // Calculate delta x and y per move
    if (distance_ > 0) {
        dx_ = (target_x_ - x_) / distance_ * speed_;
        dy_ = (target_y_ - y_) / distance_ * speed_;
    } else {
        dx_ = 0.0f;
        dy_ = 0.0f;
    }
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Moves the projectile towards its target.
 * 
 * Updates the projectile's position based on its trajectory.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks if the projectile has collided with a tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple collision detection: check if distance between projectile and tank is less than a threshold
    const float distance = std::sqrt(std::pow(tank_x - x_, 2) + std::pow(tank_y - y_, 2));
    const float collision_threshold = 1.0f;
    
    return distance <= collision_threshold;
}