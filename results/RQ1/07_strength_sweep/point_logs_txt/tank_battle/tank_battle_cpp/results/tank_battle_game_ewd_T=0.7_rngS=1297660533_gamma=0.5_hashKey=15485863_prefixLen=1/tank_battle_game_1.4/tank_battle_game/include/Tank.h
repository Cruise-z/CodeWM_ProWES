#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing capabilities
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object
     */
    Tank();

    /**
     * @brief Moves the tank to a new position
     * 
     * @param x The x-coordinate of the new position
     * @param y The y-coordinate of the new position
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the tank
     * 
     * @return A Projectile object representing the fired projectile
     */
    class Projectile fire();

private:
    int x_;  ///< X coordinate of the tank's position
    int y_;  ///< Y coordinate of the tank's position
};

#endif // TANK_H