#ifndef TANK_H
#define TANK_H

/**
 * Tank class
 * 
 * This class represents a tank entity in the game.
 * It encapsulates the behavior of tank movement and firing.
 */
class Tank {
public:
    /**
     * Default constructor for Tank
     */
    Tank();

    /**
     * Default destructor for Tank
     */
    ~Tank();

    /**
     * Moves the tank
     * 
     * This method implements the tank's movement logic.
     */
    void move();

    /**
     * Fires a projectile from the tank
     * 
     * This method creates and launches a projectile.
     */
    void fire();
};

#endif // TANK_H