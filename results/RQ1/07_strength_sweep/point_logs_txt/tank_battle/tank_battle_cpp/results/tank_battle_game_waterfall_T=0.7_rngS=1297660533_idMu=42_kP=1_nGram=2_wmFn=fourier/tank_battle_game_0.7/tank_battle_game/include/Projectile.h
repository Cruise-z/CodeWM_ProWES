#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Simple structure to represent a 2D position
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Projectile entity class
 * 
 * This class represents a projectile in the game with movement capabilities
 * and collision detection functionality.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one unit upward
     * 
     * This method updates the projectile's position by moving it one unit
     * in the positive y direction (upward).
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile collides with a target at given coordinates
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(int target_x, int target_y) const;

private:
    Position position_;
};

#endif // PROJECTILE_H