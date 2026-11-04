#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile in the game.
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at position (0, 0).
     */
    Projectile();

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(int x, int y);

    /**
     * @brief Checks if the projectile collides with another object.
     * 
     * @return True if there is a collision, false otherwise.
     */
    bool check_collision() const;

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A struct containing the x and y coordinates.
     */
    struct Position {
        int x = 0;
        int y = 0;
    };
    
    Position get_position() const;

private:
    Position position_;
};

#endif // PROJECTILE_H