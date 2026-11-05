#ifndef TANK_H
#define TANK_H

#include <memory>

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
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
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile fired from the tank.
     * 
     * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
     */
    std::unique_ptr<class Projectile> fire();

private:
    // Tank position and state could be added here
    // For now, keeping it simple as per the design
};

#endif // TANK_H