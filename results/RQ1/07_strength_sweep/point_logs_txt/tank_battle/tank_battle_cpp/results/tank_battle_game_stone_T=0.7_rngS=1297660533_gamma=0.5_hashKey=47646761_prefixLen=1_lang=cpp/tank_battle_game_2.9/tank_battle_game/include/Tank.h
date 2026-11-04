#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It provides methods to control the tank's
 * actions within the game environment.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default properties and state.
     */
    Tank();

    /**
     * @brief Moves the tank in the game environment.
     * 
     * Implements the logic for moving the tank, potentially changing
     * its position or orientation based on game rules.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile from the current position
     * and direction of the tank.
     */
    void fire();

private:
    // Tank properties can be added here if needed
    // For example: position, health, etc.
};

#endif // TANK_H