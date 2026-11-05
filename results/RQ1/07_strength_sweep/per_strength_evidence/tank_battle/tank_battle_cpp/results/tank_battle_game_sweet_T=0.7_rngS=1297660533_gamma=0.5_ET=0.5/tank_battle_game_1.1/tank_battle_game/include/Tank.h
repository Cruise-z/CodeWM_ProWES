#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including:
 * - Movement within the game world
 * - Firing projectiles
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * This method updates the tank's position based on its movement logic
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * Creates and returns a new projectile object that can be used for collision detection
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int The x-coordinate of the tank
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int The y-coordinate of the tank
     */
    int get_y() const;

private:
    int x_; ///< Current x-coordinate of the tank
    int y_; ///< Current y-coordinate of the tank
};

#endif // TANK_H