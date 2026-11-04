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
     * Updates the tank's position based on its current velocity and orientation.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile with appropriate initial position
     * and velocity based on the tank's current orientation.
     * 
     * @return A new Projectile instance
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
    float vx_;     ///< Velocity in x-direction
    float vy_;     ///< Velocity in y-direction
    float angle_;  ///< Orientation angle in radians
};

#endif // TANK_H