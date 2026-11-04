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
     * @brief Construct a new Tank object at default position (0, 0).
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(float x, float y);

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank one step in its current direction.
     * 
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank.
     * 
     * Creates and returns a new projectile with appropriate initial
     * position and velocity based on the tank's current state.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x-coordinate of the tank.
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank.
 * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    float x_; ///< The current x-coordinate of the tank
    float y_; ///< The current y-coordinate of the tank
    float speed_; ///< The movement speed of the tank
    float direction_; ///< The current direction of the tank (in radians)
};

#endif // TANK_H