#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents the position of an entity in 2D space.
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class handles projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate.
     * @param y The initial y-coordinate.
     */
    Projectile(int x, int y);

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return The current position of the projectile.
     */
    Position get_position() const;

    /**
     * @brief Checks if the projectile has collided with a target at the specified position.
     * 
     * @param target_x The x-coordinate of the target.
     * @param target_y The y-coordinate of the target.
     * @return True if there is a collision, false otherwise.
     */
    bool check_collision(int target_x, int target_y) const;

private:
    Position position_;
};

#endif // PROJECTILE_H