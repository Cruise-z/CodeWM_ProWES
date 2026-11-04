#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile with a default position of 0.
 */
Projectile::Projectile() : position_(0) {}

/**
 * @brief Moves the projectile by a specified distance.
 * 
 * @param distance The distance to move the projectile (can be positive or negative).
 */
void Projectile::move(int distance) {
    position_ += distance;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return The current position of the projectile.
 */
int Projectile::get_position() const {
    return position_;
}

/**
 * @brief Checks if the projectile has collided with an object at a given position.
 * 
 * @param position The position to check for collision.
 * @return true if a collision occurred, false otherwise.
 */
bool Projectile::check_collision(int position) const {
    return position_ == position;
}