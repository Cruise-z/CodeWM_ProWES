#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * Initializes the projectile with default position, velocity, and state.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Destroy the Projectile object
     * 
     * Cleans up any resources held by the projectile.
     */
    ~Projectile();

    /**
     * @brief Move the projectile in the game world
     * 
     * Updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check for collisions with other game objects
     * 
     * Determines if the projectile has collided with any other entities.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the current x coordinate
     * 
     * @return int x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return int y coordinate
     */
    int get_y() const;

    /**
     * @brief Check if the projectile is active
     * 
     * @return true if projectile is active, false otherwise
     */
    bool is_active() const;

private:
    // Projectile position and state variables
    int x_;           ///< X coordinate of projectile position
    int y_;           ///< Y coordinate of projectile position
    int velocity_x_;  ///< X component of projectile velocity
    int velocity_y_;  ///< Y component of projectile velocity
    bool active_;     ///< Whether the projectile is currently active
};

#endif // PROJECTILE_H