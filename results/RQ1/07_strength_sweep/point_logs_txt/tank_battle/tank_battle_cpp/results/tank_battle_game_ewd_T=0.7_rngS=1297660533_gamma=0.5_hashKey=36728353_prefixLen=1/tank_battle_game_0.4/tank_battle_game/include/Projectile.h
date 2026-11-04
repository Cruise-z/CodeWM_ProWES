#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It maintains the projectile's position
 * and provides methods to control its movement and check for collisions.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile at position 0.
     */
    Projectile();

    /**
     * @brief Moves the projectile forward.
     * 
     * Increases the projectile's position by 1 unit.
     */
    void move();

    /**
     * @brief Checks for collision with another object.
     * 
     * Determines if the projectile has collided with a target at the specified position.
     * 
     * @param target_position The position of the target to check collision against.
     * @return True if a collision occurs, false otherwise.
     */
    bool check_collision(int target_position) const;

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return The x-coordinate position of the projectile.
     */
    int get_position() const;

private:
    int position_;  ///< The current x-coordinate position of the projectile
};

#endif // PROJECTILE_H