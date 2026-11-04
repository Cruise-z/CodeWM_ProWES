#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * movement and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Moves the tank one unit to the right
     * 
     * Updates the tank's position by moving it one unit horizontally
     * to the right.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * 
     * Creates and returns a new projectile at the current tank position.
     * The caller is responsible for managing the lifetime of the returned
     * projectile pointer.
     * 
     * @return Pointer to the newly fired projectile
     */
    Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x-coordinate of the tank
    int y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H