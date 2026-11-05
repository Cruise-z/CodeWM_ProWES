#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It provides an interface for interacting with
 * the tank's state and actions within the game engine.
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
     * This method handles the tank's movement logic. The implementation
     * should define how the tank moves within the game world.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's position.
     * It should return a pointer to the newly created projectile.
     * 
     * @return Projectile* Pointer to the fired projectile
     */
    class Projectile* fire();

private:
    // Tank position and state variables
    int x_;      ///< X coordinate of the tank's position
    int y_;      ///< Y coordinate of the tank's position
    int health_; ///< Current health of the tank
};

#endif // TANK_H