#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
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
     * @return A new Projectile object
     */
    class Projectile fire();

private:
    int x_;
    int y_;
};

#endif // TANK_H