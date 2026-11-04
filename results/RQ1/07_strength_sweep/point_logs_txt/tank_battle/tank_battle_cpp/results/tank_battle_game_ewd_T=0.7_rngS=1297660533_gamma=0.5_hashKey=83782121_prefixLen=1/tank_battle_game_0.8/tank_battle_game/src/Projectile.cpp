#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y), direction_(0) {}

/**
 * @brief Moves the projectile one unit in its current direction.
 * 
 * This method updates the projectile's position based on its current direction.
 */
void Projectile::move() {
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
 * @brief Checks for collision with the tank.
 * 
 * Determines if the projectile has collided with the tank and updates
 * the score if a collision occurs.
 * 
 * @param score Reference to the scoring system to update on collision
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(Score& score) {
    // For simplicity, we assume collision occurs when projectile and tank are at the same position
    // In a real implementation, this would involve more sophisticated collision detection
    return false; // Placeholder implementation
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