#ifndef TANK_H
#define TANK_H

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
     * @brief Move the tank
     * 
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a projectile fired by the tank.
     * 
     * @return Projectile The fired projectile
     */
    class Projectile fire();

private:
    int position_;      ///< Current x-position of the tank
    int direction_;     ///< Direction the tank is facing (in degrees)
};

#endif // TANK_H