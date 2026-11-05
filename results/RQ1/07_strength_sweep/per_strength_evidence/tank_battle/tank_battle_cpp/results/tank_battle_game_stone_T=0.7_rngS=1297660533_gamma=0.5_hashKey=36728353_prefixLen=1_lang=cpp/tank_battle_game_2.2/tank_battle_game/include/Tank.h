#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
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
     * @brief Move the tank to a new position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @param start_x The starting x coordinate of the projectile
     * @param start_y The starting y coordinate of the projectile
     * @param target_x The target x coordinate
     * @param target_y The target y coordinate
     * @return Projectile The fired projectile
     */
    Projectile fire(int start_x, int start_y, int target_x, int target_y);

private:
    int x_; ///< Current x coordinate of the tank
    int y_; ///< Current y coordinate of the tank
};

#endif // TANK_H