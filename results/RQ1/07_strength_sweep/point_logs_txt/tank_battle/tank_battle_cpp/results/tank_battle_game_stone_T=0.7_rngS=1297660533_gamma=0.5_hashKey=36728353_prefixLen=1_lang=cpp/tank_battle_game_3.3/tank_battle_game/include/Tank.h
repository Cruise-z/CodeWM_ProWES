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
     * @brief Move the tank to a new position
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank's current position
     * @return Projectile object fired from this tank
     */
    class Projectile fire() const;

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
    int x_;
    int y_;
};

#endif // TANK_H