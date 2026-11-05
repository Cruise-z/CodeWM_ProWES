#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at position (0, 0).
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(int x, int y);

    /**
     * @brief Moves the projectile one step forward.
     * 
     * The projectile moves along the y-axis by default.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with a target.
     * 
     * @param target_x The x-coordinate of the target
     * @param target_y The y-coordinate of the target
     * @return true if the projectile has collided with the target, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A struct containing the x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

private:
    Position position_;  ///< The current position of the projectile
};

#endif // PROJECTILE_H