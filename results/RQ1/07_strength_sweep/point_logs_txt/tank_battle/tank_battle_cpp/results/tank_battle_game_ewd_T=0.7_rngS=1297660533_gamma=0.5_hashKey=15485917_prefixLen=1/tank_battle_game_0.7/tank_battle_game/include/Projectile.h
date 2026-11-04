#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides an interface for interacting
 * with the projectile's state and actions.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param direction Direction of travel in degrees
     */
    Projectile(int x = 0, int y = 0, int direction = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method updates the projectile's position based on its direction
     * and speed. The implementation may include boundary checks.
     */
    void move();

    /**
     * @brief Check for collisions with other entities
     * 
     * This method determines if the projectile has collided with any
     * other game entities such as tanks or obstacles.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the current x position
     * 
     * @return int Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y position
     * 
     * @return int Current y coordinate
     */
    int get_y() const;

    /**
     * @brief Check if the projectile is active
     * 
     * @return true if the projectile is still in flight, false if it has
     *         expired or hit something
     */
    bool is_active() const;

private:
    // Projectile properties
    int x_position_;      ///< X coordinate of the projectile's position
    int y_position_;      ///< Y coordinate of the projectile's position
    int direction_;       ///< Direction the projectile is traveling (in degrees)
    int speed_;           ///< Movement speed of the projectile
    bool is_active_;      ///< Flag indicating if the projectile is currently active
};

#endif // PROJECTILE_H