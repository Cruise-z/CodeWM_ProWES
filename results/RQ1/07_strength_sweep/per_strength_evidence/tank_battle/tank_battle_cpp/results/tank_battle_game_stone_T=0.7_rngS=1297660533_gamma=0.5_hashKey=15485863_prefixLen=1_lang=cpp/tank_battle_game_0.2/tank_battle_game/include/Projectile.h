#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the specified position
     * @param x The x-coordinate of the projectile's initial position
     * @param y The y-coordinate of the projectile's initial position
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the projectile by the specified offset
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Checks if this projectile collides with a given tank
     * @param tank The tank to check collision against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * @return The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * @return The y-coordinate
     */
    float get_y() const;

private:
    float x_;  //!< The x-coordinate of the projectile's position
    float y_;  //!< The y-coordinate of the projectile's position
};

#endif // PROJECTILE_H