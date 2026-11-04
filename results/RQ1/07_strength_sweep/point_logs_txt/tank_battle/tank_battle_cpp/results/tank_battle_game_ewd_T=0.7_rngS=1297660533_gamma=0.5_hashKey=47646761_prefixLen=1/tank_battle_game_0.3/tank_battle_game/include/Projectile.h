#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

// Forward declaration of Tank class
class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(float x, float y);

    /**
     * @brief Moves the projectile by a relative amount.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move_by(float dx, float dy);

    /**
     * @brief Checks if this projectile collides with a given tank.
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A pair containing the x and y coordinates
     */
    std::pair<float, float> getPosition() const;

private:
    float x_; ///< X-coordinate of the projectile's position
    float y_; ///< Y-coordinate of the projectile's position
};

#endif // PROJECTILE_H