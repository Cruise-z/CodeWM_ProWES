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
     * @brief Constructs a new Tank object.
     */
    Tank();

    /**
     * @brief Moves the tank.
     * 
     * This method implements the tank's movement logic.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * This method handles the firing mechanism of the tank.
     */
    void fire();

private:
    // Tank properties can be added here if needed
    // For example: position, health, etc.
};

#endif // TANK_H