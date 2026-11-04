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
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Tank(int x, int y);

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int Current y-coordinate
     */
    int get_y() const;

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @param direction_x Direction vector x-component
     * @param direction_y Direction vector y-component
     */
    void fire(int direction_x, int direction_y);

private:
    int x_; ///< Current x-coordinate of the tank
    int y_; ///< Current y-coordinate of the tank
};

#endif // TANK_H