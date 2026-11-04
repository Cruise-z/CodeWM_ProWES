#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(float x, float y);

    /**
     * @brief Moves the projectile by a relative amount.
     * 
     * @param dx The change in x-coordinate.
     * @param dy The change in y-coordinate.
     */
    void move_by(float dx, float dy);

    /**
     * @brief Checks if the projectile collides with a tank.
     * 
     * @param tank The tank to check collision against.
     * @return true if collision occurred, false otherwise.
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate.
     */
    float get_y() const;

private:
    float x_;
    float y_;
};

#endif // PROJECTILE_H