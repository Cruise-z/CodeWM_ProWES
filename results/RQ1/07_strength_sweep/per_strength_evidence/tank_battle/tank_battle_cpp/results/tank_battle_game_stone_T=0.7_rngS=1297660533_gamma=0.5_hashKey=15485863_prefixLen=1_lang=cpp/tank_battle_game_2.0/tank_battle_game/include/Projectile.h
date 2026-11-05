#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position
 * and movement capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the origin (0, 0).
     */
    Projectile();

    /**
     * @brief Destroys the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x The x-coordinate of the new position.
     * @param y The y-coordinate of the new position.
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A struct containing the x and y coordinates of the projectile's position.
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

private:
    // Current position of the projectile
    Position position_;
};

#endif // PROJECTILE_H