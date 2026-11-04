#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It manages the tank's position and orientation
 * within the game world.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    explicit Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank in its current direction.
     * 
     * Updates the tank's position based on its speed and direction.
     * This method should be called each frame to update the tank's location.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank.
     * 
     * Creates and launches a new projectile from the tank's current position
     * in the direction the tank is facing.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x-coordinate of the tank.
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank.
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

    /**
     * @brief Get the current direction of the tank.
     * 
     * @return float The direction in radians
     */
    float get_direction() const;

    /**
     * @brief Set the direction of the tank.
     * 
     * @param direction The new direction in radians
     */
    void set_direction(float direction);

private:
    // Tank properties
    float x_;           ///< Current x-coordinate
    float y_;           ///< Current y-coordinate
    float direction_;   ///< Direction in radians
    static constexpr float kSpeed_ = 1.0f;  ///< Movement speed
};

#endif // TANK_H