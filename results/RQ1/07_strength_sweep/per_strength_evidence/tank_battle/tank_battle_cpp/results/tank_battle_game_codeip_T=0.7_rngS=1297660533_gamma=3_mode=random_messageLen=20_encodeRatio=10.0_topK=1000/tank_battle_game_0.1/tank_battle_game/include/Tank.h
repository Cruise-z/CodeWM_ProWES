#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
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
    void move(float x, float y);

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return float The x coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return float The y coordinate
     */
    float get_y() const;

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    float x_;  ///< Current x coordinate of the tank
    float y_;  ///< Current y coordinate of the tank
};

#endif // TANK_H