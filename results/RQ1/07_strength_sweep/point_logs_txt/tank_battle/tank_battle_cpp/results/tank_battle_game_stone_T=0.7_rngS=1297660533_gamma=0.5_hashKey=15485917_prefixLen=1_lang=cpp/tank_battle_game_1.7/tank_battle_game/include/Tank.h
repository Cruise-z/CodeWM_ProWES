/*
 * Tank.h
 * 
 * This header file declares the interface for the Tank class,
 * which represents a tank entity in the game.
 */

#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank
     * 
     * This method handles the movement logic for the tank.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile object.
     * @return Pointer to the newly created projectile
     */
    Projectile* fire();

private:
    // Private member variables can be added here if needed
    // For now, keeping it simple as per the design
};

#endif // TANK_H