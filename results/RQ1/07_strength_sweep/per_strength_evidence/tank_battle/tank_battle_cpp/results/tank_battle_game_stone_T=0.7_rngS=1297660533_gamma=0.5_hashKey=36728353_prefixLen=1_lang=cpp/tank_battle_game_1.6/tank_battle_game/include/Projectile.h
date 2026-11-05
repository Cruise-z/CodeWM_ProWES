#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param target_x Target x-coordinate for the projectile
     * @param target_y Target y-coordinate for the projectile
     */
    Projectile(int x = 0, int y = 0, int target_x = 0, int target_y = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     * 
     * Updates the projectile's position based on its trajectory
     */
    void move();

    /**
     * @brief Check if the projectile has collided with its target
     * 
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision();

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return int Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return int Current y-coordinate
     */
    int get_y() const;

private:
    int x_;           //!< Current x-coordinate of the projectile
    int y_;           //!< Current y-coordinate of the projectile
    int target_x_;    //!< Target x-coordinate for the projectile
    int target_y_;    //!< Target y-coordinate for the projectile
    bool collided_;   //!< Flag indicating if collision has occurred
};

#endif // PROJECTILE_H