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
     * Move the tank
     * This method handles the tank's movement logic
     */
    void move();

    /**
     * Fire a projectile
     * This method handles the tank's firing logic
     */
    void fire();
};

#endif // TANK_H