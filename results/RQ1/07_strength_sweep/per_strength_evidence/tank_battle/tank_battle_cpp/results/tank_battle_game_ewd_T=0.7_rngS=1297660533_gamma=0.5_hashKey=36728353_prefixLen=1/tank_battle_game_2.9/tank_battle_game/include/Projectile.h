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
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check for collision with other entities
     * 
     * This method determines if the projectile has collided with any other
     * game entities such as tanks or obstacles.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the projectile's current x coordinate
     * 
     * @return int The x coordinate of the projectile
     */
    int get_x() const;

    /**
     * @brief Get the projectile's current y coordinate
     * 
     * @return int The y coordinate of the projectile
     */
    int get_y() const;

private:
    // Projectile position coordinates
    int x_;
    int y_;
    
    // Projectile velocity in x and y directions
    int velocity_x_;
    int velocity_y_;
    
    // Flag indicating whether the projectile is active (in flight)
    bool active_;
};

#endif // PROJECTILE_H