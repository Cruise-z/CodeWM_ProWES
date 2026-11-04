#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including movement capabilities and firing mechanics.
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
     * @brief Move the tank in the current direction
     * 
     * This method updates the tank's position based on its current velocity
     * and direction. It handles basic movement logic within the game world.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's current
     * position and orientation. It handles the firing mechanism and projectile
     * initialization.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    // Tank position and state variables
    float x_;
    float y_;
    float direction_;
    float speed_;
};

#endif // TANK_H