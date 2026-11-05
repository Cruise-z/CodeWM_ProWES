#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including its position,
 * movement capabilities, and ability to fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Move the tank to a new position
     * 
     * @param new_x New x-coordinate
     * @param new_y New y-coordinate
     */
    void move(int new_x, int new_y);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x-coordinate of the tank
    int y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H