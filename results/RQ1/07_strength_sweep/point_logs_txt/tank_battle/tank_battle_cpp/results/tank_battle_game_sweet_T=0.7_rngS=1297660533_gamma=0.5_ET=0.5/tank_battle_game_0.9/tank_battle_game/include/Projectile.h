#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with other game entities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param direction_x The x-component of the projectile's direction.
     * @param direction_y The y-component of the projectile's direction.
     */
    Projectile(int x = 0, int y = 0, int direction_x = 0, int direction_y = 0);

    /**
     * @brief Moves the projectile according to its direction.
     * 
     * Updates the projectile's position based on its velocity vector.
     */
    void move();

    /**
     * @brief Checks for collision with another game entity.
     * 
     * Determines whether this projectile has collided with the specified tank.
     * 
     * @param other The tank to check collision against.
     * @return true if a collision occurs, false otherwise.
     */
    bool check_collision(const class Tank& other) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate.
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate.
     */
    int get_y() const;

private:
    int x_;           ///< The x-coordinate of the projectile's position.
    int y_;           ///< The y-coordinate of the projectile's position.
    int direction_x_; ///< The x-component of the projectile's direction.
    int direction_y_; ///< The y-component of the projectile's direction.
};

#endif // PROJECTILE_H