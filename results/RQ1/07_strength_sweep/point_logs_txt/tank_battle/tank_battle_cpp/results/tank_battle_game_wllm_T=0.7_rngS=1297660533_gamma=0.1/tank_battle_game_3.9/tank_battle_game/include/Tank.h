#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including movement capabilities and firing mechanics.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the origin.
     * 
     * Initializes the tank at position (0, 0) with default orientation.
     */
    Tank();

    /**
     * @brief Constructs a new Tank instance at specified position.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(float x, float y);

    /**
     * @brief Moves the tank in the current direction.
     * 
     * Updates the tank's position based on its movement speed and direction.
     * This method should be called regularly to update the tank's position
     * during gameplay.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile in the direction the tank is facing.
     * The projectile will have the tank's current position as its starting point.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank's position
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank's position
     */
    float get_y() const;

    /**
     * @brief Sets the position of the tank.
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void set_position(float x, float y);

private:
    float x_;           ///< Current x-coordinate of the tank
    float y_;           ///< Current y-coordinate of the tank
    float speed_;       ///< Movement speed of the tank
    float direction_;   ///< Direction the tank is facing (in radians)
};

#endif // TANK_H