#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including its position
 * and movement capabilities, as well as collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with a default position of 0.
     */
    Projectile();

    /**
     * @brief Moves the projectile by a specified distance.
     * 
     * @param distance The distance to move the projectile (can be positive or negative).
     */
    void move(int distance);

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return The current position of the projectile.
     */
    int get_position() const;

    /**
     * @brief Checks if the projectile has collided with an object at a given position.
     * 
     * @param position The position to check for collision.
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision(int position) const;

private:
    int position_; ///< The current position of the projectile
};

#endif // PROJECTILE_H