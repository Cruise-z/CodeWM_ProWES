#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return int The x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return int The y coordinate
     */
    int get_y() const;

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    int x_;  //!< Current x coordinate of the tank
    int y_;  //!< Current y coordinate of the tank
};

#endif // TANK_H