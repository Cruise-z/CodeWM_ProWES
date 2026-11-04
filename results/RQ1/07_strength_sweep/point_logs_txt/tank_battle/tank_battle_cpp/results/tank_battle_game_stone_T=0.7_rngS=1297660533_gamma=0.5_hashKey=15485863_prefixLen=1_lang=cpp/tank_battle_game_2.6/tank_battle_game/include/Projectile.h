#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param vel_x The x-component of the projectile's velocity
     * @param vel_y The y-component of the projectile's velocity
     */
    Projectile(int x, int y, int vel_x, int vel_y);

    /**
     * @brief Moves the projectile based on its velocity
     * 
     * Updates the projectile's position according to its velocity vector.
     */
    void move();

    /**
     * @brief Checks for collision with a tank
     * 
     * Determines if the projectile has collided with the specified tank
     * based on their positions.
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return The x-coordinate of the projectile
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return The y-coordinate of the projectile
     */
    int get_y() const;

private:
    int x_;     ///< The x-coordinate of the projectile's position
    int y_;     ///< The y-coordinate of the projectile's position
    int vel_x_; ///< The x-component of the projectile's velocity
    int vel_y_; ///< The y-component of the projectile's velocity
};

#endif // PROJECTILE_H