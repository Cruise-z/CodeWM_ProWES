#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {
}

/**
 * @brief Destroys the Projectile instance.
 */
Projectile::~Projectile() = default;

/**
 * @brief Moves the projectile by the specified offsets.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if the projectile and tank are close enough to collide, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Calculate the distance squared between projectile and tank
    int dx = x_ - tank_x;
    int dy = y_ - tank_y;
    int distance_squared = dx * dx + dy * dy;
    
    // Collision occurs if distance is less than or equal to 1 unit
    // Using squared distance to avoid expensive sqrt calculation
    return distance_squared <= 1;
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}