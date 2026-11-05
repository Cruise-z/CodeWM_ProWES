#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection with tanks. It maintains its position
 * and trajectory until it either hits a target or expires.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * @param start_x The initial x-coordinate of the projectile
     * @param start_y The initial y-coordinate of the projectile
     * @param target_x The target x-coordinate for the projectile
     * @param target_y The target y-coordinate for the projectile
     */
    Projectile(float start_x = 0.0f, float start_y = 0.0f, float target_x = 0.0f, float target_y = 0.0f);

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile
     */
    float get_y() const;

    /**
     * @brief Moves the projectile towards its target.
     * 
     * Updates the projectile's position based on its trajectory.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with a tank.
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Tank& tank) const;

private:
    float x_;           ///< Current x-coordinate of the projectile
    float y_;           ///< Current y-coordinate of the projectile
    float target_x_;    ///< Target x-coordinate for the projectile
    float target_y_;    ///< Target y-coordinate for the projectile
    float speed_;       ///< Speed of the projectile movement
    float distance_;    ///< Distance to target
    float dx_;          ///< Delta x per move
    float dy_;          ///< Delta y per move
};

#endif // PROJECTILE_H