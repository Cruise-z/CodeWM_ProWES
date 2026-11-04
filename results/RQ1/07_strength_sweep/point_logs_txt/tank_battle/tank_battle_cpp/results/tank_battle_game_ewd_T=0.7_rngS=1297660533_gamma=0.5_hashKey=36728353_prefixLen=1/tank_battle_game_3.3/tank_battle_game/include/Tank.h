#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * its position and movement capabilities.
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
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current x position of the tank
     * 
     * @return int Current x position
     */
    int get_position_x() const;

    /**
     * @brief Get the current y position of the tank
     * 
     * @return int Current y position
     */
    int get_position_y() const;

private:
    int x_; ///< X coordinate of the tank's position
    int y_; ///< Y coordinate of the tank's position
};

#endif // TANK_H