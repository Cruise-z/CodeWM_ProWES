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
     * Initializes the projectile at a given position with a direction.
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
     * @brief Move the projectile
     * 
     * Updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * @brief Check for collisions with other objects
     * 
     * Determines if the projectile has collided with any other game objects.
     * 
     * @return true if collision detected
     * @return false if no collision
     */
    bool check_collision();

    /**
     * @brief Get the projectile's current x position
     * 
     * @return int x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the projectile's current y position
     * 
     * @return int y coordinate
     */
    int get_y() const;

private:
    // Projectile position
    int x_;
    int y_;
    
    // Projectile velocity
    int velocity_x_;
    int velocity_y_;
    
    // Projectile state
    bool is_active_;
};

#endif // PROJECTILE_H