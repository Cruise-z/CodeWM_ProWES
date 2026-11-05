#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Check if the projectile collides with a tank
     * @param tank The tank to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool checkCollision(const Tank& tank) const;

    /**
     * @brief Get the projectile's current x position
     * @return The x coordinate
     */
    int getX() const;

    /**
     * @brief Get the projectile's current y position
     * @return The y coordinate
     */
    int getY() const;

    /**
     * @brief Set the projectile's position
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void setPosition(int x, int y);

private:
    int x_;  //!< The x coordinate of the projectile's position
    int y_;  //!< The y coordinate of the projectile's position
};

#endif // PROJECTILE_H