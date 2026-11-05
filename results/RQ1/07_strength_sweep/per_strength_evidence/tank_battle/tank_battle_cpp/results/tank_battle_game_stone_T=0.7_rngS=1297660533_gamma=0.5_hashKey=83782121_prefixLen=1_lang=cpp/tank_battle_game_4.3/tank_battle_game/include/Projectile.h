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
     * @brief Constructs a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(int x, int y);

    /**
     * @brief Moves the projectile one unit to the right
     * 
     * Updates the projectile's position by moving it one unit horizontally
     * to the right.
     */
    void move();

    /**
     * @brief Checks if the projectile collides with a target at given coordinates
     * 
     * @param target_x X-coordinate of the target
     * @param target_y Y-coordinate of the target
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x-coordinate of the projectile
    int y_;  ///< Current y-coordinate of the projectile
};

#endif // PROJECTILE_H