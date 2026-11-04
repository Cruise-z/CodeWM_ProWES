#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param dx The change in x per move (velocity).
     * @param dy The change in y per move (velocity).
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile collides with another object.
     * 
     * @param other_x The x-coordinate of the other object.
     * @param other_y The y-coordinate of the other object.
     * @param radius The radius of the other object for collision detection.
     * @return True if collision occurs, false otherwise.
     */
    bool check_collision(int other_x, int other_y, int radius) const;

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return A struct containing the x and y coordinates.
     */
    struct Position {
        int x = 0;
        int y = 0;
    };
    
    Position get_position() const;

private:
    Position position_;  ///< Current position of the projectile
    int dx_;             ///< Change in x per move (velocity)
    int dy_;             ///< Change in y per move (velocity)
};

#endif // PROJECTILE_H