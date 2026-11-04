#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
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
     * @brief Moves the projectile by a given offset.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Checks for collision with a given tank.
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile
     */
    float get_y() const;

private:
    float x_;  ///< The current x-coordinate of the projectile
    float y_;  ///< The current y-coordinate of the projectile
};

#endif // PROJECTILE_H