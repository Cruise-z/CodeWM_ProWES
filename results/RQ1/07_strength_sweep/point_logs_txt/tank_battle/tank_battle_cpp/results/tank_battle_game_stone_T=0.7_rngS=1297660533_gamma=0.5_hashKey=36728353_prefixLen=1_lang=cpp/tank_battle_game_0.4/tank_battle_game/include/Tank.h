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
     * @brief Constructs a new Tank instance.
     */
    Tank();

    /**
     * @brief Moves the tank.
     * 
     * Implements the tank's movement logic.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile from the tank's position.
     */
    void fire();

private:
    // Tank position and state variables can be added here
    // For now, keeping it simple as per the interface design
};

#endif // TANK_H