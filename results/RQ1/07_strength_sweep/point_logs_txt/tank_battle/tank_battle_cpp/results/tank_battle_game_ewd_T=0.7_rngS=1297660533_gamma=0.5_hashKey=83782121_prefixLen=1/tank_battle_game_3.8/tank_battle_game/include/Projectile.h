#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It manages the projectile's position
 * and state within the game world.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroys the Projectile object
     */
    ~Projectile();

    /**
     * @brief Moves the projectile in the game world
     * 
     * This method updates the projectile's position based on its current
     * direction and speed. The actual implementation would depend on game
     * physics and trajectory calculations.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects
     * 
     * This method determines whether the projectile has collided with
     * another object in the game world, such as a tank or obstacle.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state variables
    int x_position_;
    int y_position_;
    int velocity_x_;
    int velocity_y_;
    bool is_active_;
};

#endif // PROJECTILE_H