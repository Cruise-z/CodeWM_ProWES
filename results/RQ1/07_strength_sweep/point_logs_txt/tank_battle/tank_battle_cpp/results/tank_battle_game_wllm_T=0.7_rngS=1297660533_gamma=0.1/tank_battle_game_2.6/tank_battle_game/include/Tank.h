#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at position (0, 0).
     */
    Tank();

    /**
     * @brief Constructs a new Tank instance at the specified position.
     * 
     * @param x The initial x-coordinate of the tank.
     * @param y The initial y-coordinate of the tank.
     */
    Tank(float x, float y);

    /**
     * @brief Moves the tank one unit in the current direction.
     * 
     * This method updates the tank's position based on its current direction
     * and speed.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * This method creates a new projectile at the tank's current position
     * with a predefined velocity.
     * 
     * @return A new Projectile instance.
     */
    class Projectile fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank.
     */
    float get_y() const;

private:
    float x_;       ///< The current x-coordinate of the tank.
    float y_;       ///< The current y-coordinate of the tank.
    float speed_;   ///< The speed of the tank.
    float direction_; ///< The current direction of the tank in radians.
};

#endif // TANK_H