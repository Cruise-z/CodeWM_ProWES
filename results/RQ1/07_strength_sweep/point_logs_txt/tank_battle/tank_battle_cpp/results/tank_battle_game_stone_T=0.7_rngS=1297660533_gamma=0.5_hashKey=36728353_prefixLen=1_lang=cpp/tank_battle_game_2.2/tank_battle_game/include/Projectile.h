#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param start_x The starting x coordinate
     * @param start_y The starting y coordinate
     * @param target_x The target x coordinate
     * @param target_y The target y coordinate
     */
    Projectile(int start_x, int start_y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     * 
     * Updates the projectile's position based on its trajectory.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x The x coordinate of the target
     * @param target_y The y coordinate of the target
     * @return true if the projectile has reached or passed the target
     * @return false otherwise
     */
    bool check_collision(int target_x, int target_y);

private:
    int x_;        ///< Current x coordinate of the projectile
    int y_;        ///< Current y coordinate of the projectile
    int target_x_; ///< Target x coordinate
    int target_y_; ///< Target y coordinate
    int speed_;    ///< Speed of the projectile (pixels per move)
};

#endif // PROJECTILE_H