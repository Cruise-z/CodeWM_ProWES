#include "Projectile.h"
#include <stdexcept>

/**
 * @brief Constructs a new Projectile object at a specified position.
 * 
 * @param x_initial Initial X coordinate
 * @param y_initial Initial Y coordinate
 */
Projectile::Projectile(int x_initial, int y_initial)
    : position_(x_initial, y_initial) {}

/**
 * @brief Destroys the Projectile object.
 */
Projectile::~Projectile() = default;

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
 * @brief Checks for collision with another object.
 * 
 * @param other_position Position to check collision against
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision(const Point& other_position) const {
    return (position_.x == other_position.x && position_.y == other_position.y);
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return Current position as a Point structure
 */
Projectile::Point Projectile::get_position() const {
    return position_;
}