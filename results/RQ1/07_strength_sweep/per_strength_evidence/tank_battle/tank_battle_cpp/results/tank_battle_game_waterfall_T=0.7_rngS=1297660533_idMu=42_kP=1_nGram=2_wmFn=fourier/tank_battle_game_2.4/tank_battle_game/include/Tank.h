#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank represents a game entity that can move and fire projectiles.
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
     * This method updates the tank's position based on its velocity and direction.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile in the tank's current direction.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    // Tank position coordinates
    float x_;
    float y_;
    
    // Tank direction in degrees (0 = right, 90 = up, 180 = left, 270 = down)
    float direction_;
    
    // Tank speed in units per second
    float speed_;
};

#endif // TANK_H