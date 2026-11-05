#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including its position,
 * movement capabilities, and firing mechanism.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @param target_x Target x-coordinate for the projectile
     * @param target_y Target y-coordinate for the projectile
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire(int target_x, int target_y);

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

private:
    int x_; //!< Current x-coordinate of the tank
    int y_; //!< Current y-coordinate of the tank
};

#endif // TANK_H