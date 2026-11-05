/*
 * Projectile.h
 *
 * This header file declares the Projectile class, which represents a projectile
 * entity in the TankGame.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank; // Forward declaration to avoid circular dependency

/**
 * @brief Represents a projectile entity in the game
 *
 * This class encapsulates the behavior and properties of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     *
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param target_x Target x-coordinate for the projectile to move towards
     * @param target_y Target y-coordinate for the projectile to move towards
     */
    Projectile(int x, int y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     *
     * Updates the projectile's position based on its velocity
     */
    void move();

    /**
     * @brief Get the current x-coordinate of the projectile
     *
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     *
     * @return Current y-coordinate
     */
    int get_y() const;

    /**
     * @brief Check if the projectile collides with a tank
     *
     * @param tank The tank to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(const Tank& tank) const;

private:
    int x_;           //!< Current x-coordinate of the projectile
    int y_;           //!< Current y-coordinate of the projectile
    int target_x_;    //!< Target x-coordinate for the projectile
    int target_y_;    //!< Target y-coordinate for the projectile
    int speed_;       //!< Speed of the projectile (pixels per move)
    static constexpr int kCollisionThreshold = 5; //!< Collision detection threshold
};

#endif // PROJECTILE_H