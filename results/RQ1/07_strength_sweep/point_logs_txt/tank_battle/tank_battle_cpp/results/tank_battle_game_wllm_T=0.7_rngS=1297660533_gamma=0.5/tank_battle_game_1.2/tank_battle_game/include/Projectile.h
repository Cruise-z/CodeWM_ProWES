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
     * @brief Constructs a new Projectile object at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param dx The change in x-coordinate per move.
     * @param dy The change in y-coordinate per move.
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Moves the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Checks if the projectile collides with a target.
     * 
     * @param target_x The x-coordinate of the target.
     * @param target_y The y-coordinate of the target.
     * @param radius The radius of the target for collision detection.
     * @return True if the projectile collides with the target, false otherwise.
     */
    bool check_collision(float target_x, float target_y, float radius) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile.
     */
    float get_y() const;

private:
    float x_;
    float y_;
    float dx_;
    float dy_;
};

#endif // PROJECTILE_H