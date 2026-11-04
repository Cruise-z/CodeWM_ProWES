#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * This class encapsulates the behavior of a tank including movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object.
     */
    Tank();

    /**
     * @brief Moves the tank in the game world.
     * 
     * This method updates the tank's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * This method creates and launches a projectile from the tank's current position.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    // Tank position (x, y)
    double x_;
    double y_;
    
    // Tank direction in degrees
    double direction_;
    
    // Tank speed
    double speed_;
};

#endif // TANK_H