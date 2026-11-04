#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing projectiles.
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
     * @brief Move the tank one unit in the current direction
     * 
     * This method updates the tank's position based on its current direction.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile object
     * that starts from the tank's current position.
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
    int direction_; ///< Direction the tank is facing (in degrees)
};

#endif // TANK_H