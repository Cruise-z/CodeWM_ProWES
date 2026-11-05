#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the origin.
     */
    Tank();

    /**
     * @brief Constructs a new Tank object at specified coordinates.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(float x, float y);

    /**
     * @brief Moves the tank one unit in the current direction.
     * 
     * This method updates the tank's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * This method creates a new projectile at the tank's current position
     * with the tank's current direction and speed.
     * 
     * @return A new Projectile object
     */
    class Projectile fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank
     */
    float get_y() const;

private:
    float x_;      ///< Current x-coordinate of the tank
    float y_;      ///< Current y-coordinate of the tank
    float direction_; ///< Direction the tank is facing (in radians)
    float speed_;   ///< Movement speed of the tank
};

#endif // TANK_H