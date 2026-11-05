#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing capabilities. It manages the tank's position and orientation.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at default position (0, 0)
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
     * @brief Move the tank forward
     * 
     * Updates the tank's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * Creates and returns a new projectile at the tank's current position
     * with the tank's current direction and speed.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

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

private:
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float speed_;  ///< Movement speed
};

#endif // TANK_H