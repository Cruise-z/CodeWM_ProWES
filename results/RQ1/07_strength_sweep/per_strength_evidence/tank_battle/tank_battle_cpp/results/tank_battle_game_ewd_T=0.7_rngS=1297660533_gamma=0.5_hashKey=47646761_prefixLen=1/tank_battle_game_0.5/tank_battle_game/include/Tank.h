#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return Current y coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x coordinate
    int y_;  ///< Current y coordinate
};

#endif // TANK_H