#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
 * and firing capabilities. It maintains the tank's position and orientation.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the origin.
     * 
     * Initializes the tank at position (0, 0) with no rotation.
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
     * @brief Moves the tank forward.
     * 
     * Updates the tank's position based on its current direction and speed.
     * This is a simplified implementation that moves the tank one unit forward
     * in its current direction.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile with initial position and velocity
     * based on the tank's current position and direction.
     * 
     * @return A new Projectile instance
     */
    class Projectile fire() const;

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
    float x_;     ///< The x-coordinate of the tank's position
    float y_;     ///< The y-coordinate of the tank's position
    float angle_; ///< The rotation angle of the tank in radians
};

#endif // TANK_H