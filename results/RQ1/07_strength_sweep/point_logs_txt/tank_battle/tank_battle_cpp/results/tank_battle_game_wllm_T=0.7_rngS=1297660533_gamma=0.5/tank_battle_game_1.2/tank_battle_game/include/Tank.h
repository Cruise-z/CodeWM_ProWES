#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Constructs a new Tank object at the specified position.
     * 
     * @param x The initial x-coordinate of the tank.
     * @param y The initial y-coordinate of the tank.
     */
    Tank(float x, float y);

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(float x, float y);

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank.
     */
    float get_y() const;

private:
    float x_;
    float y_;
};

#endif // TANK_H