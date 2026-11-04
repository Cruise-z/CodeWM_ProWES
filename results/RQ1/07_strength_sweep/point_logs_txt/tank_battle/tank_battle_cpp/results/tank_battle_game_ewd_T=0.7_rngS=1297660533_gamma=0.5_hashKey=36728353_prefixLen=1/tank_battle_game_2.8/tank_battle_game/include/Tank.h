#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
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
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's position.
     */
    void fire();

private:
    // Tank position coordinates
    int x_;
    int y_;
    
    // Tank orientation in degrees
    int orientation_;
};

#endif // TANK_H