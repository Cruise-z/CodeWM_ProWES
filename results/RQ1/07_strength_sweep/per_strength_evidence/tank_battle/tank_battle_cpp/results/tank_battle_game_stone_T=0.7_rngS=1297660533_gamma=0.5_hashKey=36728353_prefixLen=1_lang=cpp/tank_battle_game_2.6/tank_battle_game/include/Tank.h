#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the tank's current x position
     * @return The x coordinate
     */
    int getX() const;

    /**
     * @brief Get the tank's current y position
     * @return The y coordinate
     */
    int getY() const;

    /**
     * @brief Set the tank's position
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void setPosition(int x, int y);

private:
    int x_;  //!< The x coordinate of the tank's position
    int y_;  //!< The y coordinate of the tank's position
};

#endif // TANK_H