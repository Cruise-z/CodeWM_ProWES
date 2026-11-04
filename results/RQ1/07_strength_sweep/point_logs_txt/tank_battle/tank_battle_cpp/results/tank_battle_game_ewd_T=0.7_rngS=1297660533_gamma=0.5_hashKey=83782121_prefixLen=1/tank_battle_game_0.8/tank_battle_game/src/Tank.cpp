#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(int x, int y) : x_(x), y_(y), direction_(0) {}

/**
 * @brief Moves the tank one unit in the current direction.
 * 
 * This method updates the tank's position based on its current direction.
 */
void Tank::move() {
    switch (direction_) {
        case 0: // North
            y_++;
            break;
        case 1: // East
            x_++;
            break;
        case 2: // South
            y_--;
            break;
        case 3: // West
            x_--;
            break;
    }
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and returns a new projectile at the tank's current position.
 * 
 * @return A unique pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_, y_);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate of the tank
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate of the tank
 */
int Tank::get_y() const {
    return y_;
}