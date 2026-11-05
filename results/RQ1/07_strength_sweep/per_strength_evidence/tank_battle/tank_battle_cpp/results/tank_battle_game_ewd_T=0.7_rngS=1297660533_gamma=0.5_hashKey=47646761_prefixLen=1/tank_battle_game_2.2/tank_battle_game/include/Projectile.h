#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including movement and
 * collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * @param x The initial x-coordinate position of the projectile.
     * @param y The initial y-coordinate position of the projectile.
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Moves the projectile by the specified distance.
     * 
     * @param distance The distance to move the projectile. Positive values move right,
     *                 negative values move left.
     */
    void move(int distance);

    /**
     * @brief Checks if the projectile has collided with a target.
     * 
     * @param target_x The x-coordinate of the target.
     * @param target_y The y-coordinate of the target.
     * @return true if the projectile has collided with the target, false otherwise.
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return The x-coordinate position of the projectile.
     */
    int get_position() const;

private:
    int x_;  //!< The current x-coordinate position of the projectile.
    int y_;  //!< The current y-coordinate position of the projectile.
};

#endif // PROJECTILE_H