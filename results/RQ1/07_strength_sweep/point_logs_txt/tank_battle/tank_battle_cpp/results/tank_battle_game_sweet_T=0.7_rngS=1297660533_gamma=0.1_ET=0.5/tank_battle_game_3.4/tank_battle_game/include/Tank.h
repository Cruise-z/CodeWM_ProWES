#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing capabilities.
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
     * @brief Move the tank one step in its current direction
     * 
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's current position
     * in the tank's current direction.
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
    // Tank's current position
    float x_;
    float y_;
    
    // Tank's movement direction (angle in radians)
    float direction_;
    
    // Tank's speed
    float speed_;
};

#endif // TANK_H