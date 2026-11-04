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
     * @param x The x coordinate to move to
     * @param y The y coordinate to move to
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the tank
     * 
     * @return A new Projectile object representing the fired projectile
     */
    class Projectile fire();

private:
    int x_;  ///< Current x position of the tank
    int y_;  ///< Current y position of the tank
};

#endif // TANK_H