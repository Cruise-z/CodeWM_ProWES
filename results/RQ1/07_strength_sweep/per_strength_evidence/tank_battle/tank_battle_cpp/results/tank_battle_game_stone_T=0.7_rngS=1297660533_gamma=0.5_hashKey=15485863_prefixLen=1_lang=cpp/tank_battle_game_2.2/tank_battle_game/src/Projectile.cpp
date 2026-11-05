#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object at origin (0, 0).
 */
Projectile::Projectile() : position_(0, 0) {}

/**
 * @brief Constructs a new Projectile object at specified position.
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Projectile::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return Current position as a Point structure
 */
Point Projectile::get_position() const {
    return position_;
}

/**
 * @brief Checks for collision with another object.
 * 
 * @param other_position Position to check collision against
 * @return True if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Point& other_position) const {
    return (position_.x == other_position.x && position_.y == other_position.y);
}