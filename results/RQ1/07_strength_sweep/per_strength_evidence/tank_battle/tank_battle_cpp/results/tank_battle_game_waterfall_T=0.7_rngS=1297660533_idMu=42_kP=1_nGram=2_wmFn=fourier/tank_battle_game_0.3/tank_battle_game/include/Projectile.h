#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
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
     * This method handles the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check for collision with other objects
     * 
     * This method determines if the projectile has collided with something.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Private member variables for projectile properties
    int x_position_;
    int y_position_;
    int velocity_x_;
    int velocity_y_;
    bool active_;
};

#endif // PROJECTILE_H