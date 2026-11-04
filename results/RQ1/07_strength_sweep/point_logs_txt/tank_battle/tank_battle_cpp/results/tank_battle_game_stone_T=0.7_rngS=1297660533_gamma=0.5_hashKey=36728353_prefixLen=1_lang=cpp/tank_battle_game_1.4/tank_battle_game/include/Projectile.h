#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param target_x Target x coordinate
     * @param target_y Target y coordinate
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
     * @return false if no collision
     */
    bool check_collision() const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int Current y coordinate
     */
    int get_y() const;

private:
    int x_;           ///< Current x coordinate
    int y_;           ///< Current y coordinate
    int target_x_;    ///< Target x coordinate
    int target_y_;    ///< Target y coordinate
    int speed_;       ///< Movement speed
    bool collided_;   ///< Whether collision has occurred
};

#endif // PROJECTILE_H