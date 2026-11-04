#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
 * and firing capabilities. It maintains the tank's position and orientation
 * and provides methods to update its state.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank at a default position and orientation.
     */
    Tank();

    /**
     * @brief Moves the tank forward.
     * 
     * Updates the tank's position based on its current direction and speed.
     * This method should be called regularly to update the tank's location
     * during the game loop.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a new projectile from the tank's current position
     * and direction. The projectile will travel in the tank's facing direction
     * until it collides with an object or goes out of bounds.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    float x_;      /**< X-coordinate of the tank's position */
    float y_;      /**< Y-coordinate of the tank's position */
    float angle_;  /**< Angle of the tank's orientation in degrees */
};

#endif // TANK_H