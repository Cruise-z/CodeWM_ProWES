#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior and properties of a tank,
 * including its position, movement capabilities, and firing mechanics.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @param direction_x X-component of the projectile's direction
     * @param direction_y Y-component of the projectile's direction
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire(float direction_x, float direction_y);

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    float x_; /**< Current x-coordinate of the tank */
    float y_; /**< Current y-coordinate of the tank */
};

#endif // TANK_H