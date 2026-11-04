#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, trajectory, and collision detection capabilities.
 */
class Projectile {
private:
    int x_;          ///< X coordinate of the projectile's position
    int y_;          ///< Y coordinate of the projectile's position
    int target_x_;   ///< Target X coordinate
    int target_y_;   ///< Target Y coordinate
    int speed_;      ///< Speed of the projectile movement

public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param target_x Target X coordinate
     * @param target_y Target Y coordinate
     * @param speed Movement speed (default: 1)
     */
    Projectile(int x, int y, int target_x, int target_y, int speed = 1);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile along its trajectory
     * 
     * Updates the projectile's position based on its target and speed.
     */
    void move();

    /**
     * @brief Check if the projectile has reached its target
     * 
     * @param target_x Target X coordinate to check against
     * @param target_y Target Y coordinate to check against
     * @return true if projectile has reached the target
     * @return false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * @brief Get the current X coordinate of the projectile
     * 
     * @return int Current X coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current Y coordinate of the projectile
     * 
     * @return int Current Y coordinate
     */
    int get_y() const;
};

#endif // PROJECTILE_H