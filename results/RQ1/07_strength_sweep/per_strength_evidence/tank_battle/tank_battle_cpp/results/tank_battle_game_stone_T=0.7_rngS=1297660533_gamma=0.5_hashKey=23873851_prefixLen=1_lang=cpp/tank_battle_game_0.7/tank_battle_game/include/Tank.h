#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class handles tank movement and firing behavior.
 * It can create projectiles when fired at a specified direction.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at position (0, 0)
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(float x, float y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank in its current direction
     * 
     * This method updates the tank's position based on its movement speed
     * and current direction.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * Creates and returns a new projectile instance that moves in the
     * direction the tank is currently facing.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    Projectile* fire();

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return float Current x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return float Current y coordinate
     */
    float getY() const;

private:
    float x_;      ///< Current x coordinate of the tank
    float y_;      ///< Current y coordinate of the tank
    float dx_;     ///< Velocity in x direction
    float dy_;     ///< Velocity in y direction
    float speed_;  ///< Movement speed of the tank
};

#endif // TANK_H