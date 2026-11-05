#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Simple structure to represent a 2D point
 */
struct Point {
    int x;
    int y;
};

/**
 * @brief Projectile entity class
 * 
 * This class represents a projectile in the game with position, movement capabilities,
 * and collision detection functionality. It encapsulates the behavior of a projectile entity.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param start_x Initial x coordinate
     * @param start_y Initial y coordinate
     * @param target_x Target x coordinate
     * @param target_y Target y coordinate
     */
    Projectile(int start_x, int start_y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Point representing the projectile's position
     */
    Point get_position() const;

    /**
     * @brief Move the projectile one step towards its target
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target position
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

private:
    // Current position of the projectile
    Point position_;
    
    // Target position the projectile is moving towards
    Point target_;
    
    // Movement step size
    static constexpr int STEP_SIZE = 1;
};

#endif // PROJECTILE_H