#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including its movement
 * and firing capabilities. It maintains the tank's position and orientation.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the origin.
     * 
     * Initializes the tank at position (0, 0) with no initial velocity.
     */
    Tank();

    /**
     * @brief Constructs a new Tank instance at a specified position.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(float x, float y);

    /**
     * @brief Moves the tank according to its current velocity.
     * 
     * Updates the tank's position based on its velocity. This method should
     * be called each frame to animate the tank's movement.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile with the tank's current position
     * and a predefined velocity. The projectile is initialized to move in the
     * direction the tank is facing.
     * 
     * @return A new Projectile instance
     */
    class Projectile fire();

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

private:
    float x_;      ///< The x-coordinate of the tank's position
    float y_;      ///< The y-coordinate of the tank's position
    float vx_;     ///< The x-component of the tank's velocity
    float vy_;     ///< The y-component of the tank's velocity
};

#endif // TANK_H