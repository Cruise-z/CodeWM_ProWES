#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * its position, movement, and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Move the tank by specified offset
     * 
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @return Projectile A new projectile object
     */
    class Projectile fire() const;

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

private:
    int x_; //!< Current x coordinate
    int y_; //!< Current y coordinate
};

#endif // TANK_H