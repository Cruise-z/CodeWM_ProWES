#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior and state of a tank,
 * including its position and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin
     */
    Tank();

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
     * @brief Get the current x coordinate of the tank
     * 
     * @return int Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return int Current y coordinate
     */
    int get_y() const;

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @param dx Directional change in x
     * @param dy Directional change in y
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire(int dx, int dy);

private:
    int x_;  ///< Current x coordinate
    int y_;  ///< Current y coordinate
};

#endif // TANK_H