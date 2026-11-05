#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position
 * and movement capabilities. It provides methods for moving the projectile and checking
 * for collisions with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object.
     * 
     * Initializes the projectile at position 0.
     */
    Projectile();

    /**
     * @brief Moves the projectile forward by one unit.
     * 
     * Updates the projectile's position to simulate forward movement.
     */
    void move();

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return The x-coordinate position of the projectile.
     */
    int get_position() const;

    /**
     * @brief Checks for collision with another object.
     * 
     * Determines whether this projectile has collided with another object
     * at the specified position.
     * 
     * @param other_position The x-coordinate position of the other object.
     * @return True if a collision occurred, false otherwise.
     */
    bool check_collision(int other_position) const;

private:
    int position_;  ///< The x-coordinate position of the projectile
};

#endif // PROJECTILE_H