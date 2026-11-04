#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object at the origin (0, 0).
 */
Projectile::Projectile() : position_{0, 0} {}

/**
 * @brief Destroys the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x The x-coordinate of the new position.
 * @param y The y-coordinate of the new position.
 */
void Projectile::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return A struct containing the x and y coordinates of the projectile's position.
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}