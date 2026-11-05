#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank represents a game entity that can move and fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Move the tank in the current direction
     * 
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a new projectile from the tank's position.
     */
    void fire();
};

#endif // TANK_H