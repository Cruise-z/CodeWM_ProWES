#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position
 * and movement capabilities. It provides methods for moving the projectile and
 * detecting collisions with targets.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object.
     * 
     * Initializes the projectile at a given starting position with a specified speed.
     * 
     * @param start_position The initial position of the projectile.
     * @param speed The speed at which the projectile moves.
     */
    Projectile(int start_position = 0, int speed = 10);

    /**
     * @brief Move the projectile forward based on its speed.
     * 
     * Updates the projectile's position by adding its speed to the current position.
     */
    void move();

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return int The current position of the projectile.
     */
    int get_position() const;

    /**
     * @brief Check if the projectile has collided with a target at the specified position.
     * 
     * @param target_position The position of the target to check for collision.
     * @return true If the projectile's current position matches the target position.
     * @return false If the projectile's current position does not match the target position.
     */
    bool check_collision(int target_position) const;

private:
    int position_;  ///< The current position of the projectile.
    int speed_;     ///< The speed at which the projectile moves.
};

#endif // PROJECTILE_H