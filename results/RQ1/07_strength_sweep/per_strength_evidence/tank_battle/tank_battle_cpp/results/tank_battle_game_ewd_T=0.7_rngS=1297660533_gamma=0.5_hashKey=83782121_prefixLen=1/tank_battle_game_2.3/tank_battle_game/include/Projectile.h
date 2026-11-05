#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object.
     */
    Projectile();

    /**
     * @brief Moves the projectile in the game world.
     * 
     * This method updates the projectile's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects.
     * 
     * This method determines whether the projectile has collided with any obstacles or targets.
     * 
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile position (x, y)
    double x_;
    double y_;
    
    // Projectile direction in degrees
    double direction_;
    
    // Projectile speed
    double speed_;
    
    // Whether the projectile is active (in flight)
    bool active_;
};

#endif // PROJECTILE_H