#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It provides methods to control the tank's
 * actions within the game world.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default properties such as position
     * and orientation.
     */
    Tank();

    /**
     * @brief Moves the tank in the current direction.
     * 
     * Updates the tank's position based on its current direction and speed.
     * This method should be called regularly during the game loop to
     * simulate continuous movement.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile from the tank's current position
     * and orientation. The projectile will then travel according to its own
     * physics and collision rules.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    // Tank properties would typically be defined here
    // For now, we'll keep it minimal as per the design
};

#endif // TANK_H