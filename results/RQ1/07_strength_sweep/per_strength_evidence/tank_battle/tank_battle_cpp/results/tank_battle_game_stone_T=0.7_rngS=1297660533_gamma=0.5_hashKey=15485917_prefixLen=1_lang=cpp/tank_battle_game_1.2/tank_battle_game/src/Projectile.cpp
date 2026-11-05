#include "Projectile.h"
#include <utility>

/**
 * @brief Construct a new Projectile object.
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : position_(std::make_pair(x, y)), velocity_(std::make_pair(dx, dy)) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity.
 */
void Projectile::move() {
    position_.first += velocity_.first;
    position_.second += velocity_.second;
}

/**
 * @brief Check if the projectile collides with another object.
 * 
 * @param other_x X coordinate of the other object
 * @param other_y Y coordinate of the other object
 * @param radius Radius of the other object
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(int other_x, int other_y, int radius) const {
    // Calculate distance squared between projectile and other object
    int dx = position_.first - other_x;
    int dy = position_.second - other_y;
    int distance_squared = dx * dx + dy * dy;
    
    // Compare with radius squared for collision detection
    return distance_squared <= radius * radius;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return Position as a pair of integers (x, y)
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}