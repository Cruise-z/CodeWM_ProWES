#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank by one unit in the current direction
     */
    void move();

    /**
     * @brief Fire a projectile from the tank's current position
     * @return Projectile object fired from this tank
     */
    class Projectile fire();

    /**
     * @brief Get the current x coordinate of the tank
     * @return X coordinate
     */
    int x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * @return Y coordinate
     */
    int y() const;

private:
    int x_;  //!< Current x coordinate
    int y_;  //!< Current y coordinate
};

#endif // TANK_H