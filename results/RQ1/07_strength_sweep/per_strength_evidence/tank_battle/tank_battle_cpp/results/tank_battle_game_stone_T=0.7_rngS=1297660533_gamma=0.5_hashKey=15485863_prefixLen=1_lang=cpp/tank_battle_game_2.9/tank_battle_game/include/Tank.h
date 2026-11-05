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
     * @brief Constructs a new Tank instance
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Moves the tank by a specified offset
     * 
     * @param dx Change in x-coordinate
     * @param dy Change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fires a projectile from the tank
     * 
     * @param direction_x Direction vector x-component
     * @param direction_y Direction vector y-component
     * @return True if successful, false otherwise
     */
    bool fire(int direction_x, int direction_y);

    /**
     * @brief Gets the current x-coordinate of the tank
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x-coordinate of the tank
    int y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H