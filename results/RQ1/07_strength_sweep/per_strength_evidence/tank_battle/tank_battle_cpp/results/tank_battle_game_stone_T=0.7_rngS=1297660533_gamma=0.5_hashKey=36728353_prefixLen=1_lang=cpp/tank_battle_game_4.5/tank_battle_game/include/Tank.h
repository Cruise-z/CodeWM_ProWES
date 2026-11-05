#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * movement and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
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
     * 
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Projectile The newly created projectile
     */
    class Projectile fire();

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return int The x coordinate
     */
    int x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return int The y coordinate
     */
    int y() const;

private:
    int x_; //!< Current x coordinate
    int y_; //!< Current y coordinate
};

#endif // TANK_H