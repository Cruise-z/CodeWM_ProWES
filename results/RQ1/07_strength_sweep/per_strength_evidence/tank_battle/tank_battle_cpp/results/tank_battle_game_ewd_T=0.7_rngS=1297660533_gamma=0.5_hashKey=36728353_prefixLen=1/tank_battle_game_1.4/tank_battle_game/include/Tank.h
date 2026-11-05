#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and movement capabilities.
 */
class Tank {
private:
    int x_;    ///< X coordinate of the tank's position
    int y_;    ///< Y coordinate of the tank's position

public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current X coordinate of the tank
     * 
     * @return int Current X coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current Y coordinate of the tank
     * 
     * @return int Current Y coordinate
     */
    int get_y() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @param target_x Target X coordinate
     * @param target_y Target Y coordinate
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire(int target_x, int target_y);
};

#endif // TANK_H