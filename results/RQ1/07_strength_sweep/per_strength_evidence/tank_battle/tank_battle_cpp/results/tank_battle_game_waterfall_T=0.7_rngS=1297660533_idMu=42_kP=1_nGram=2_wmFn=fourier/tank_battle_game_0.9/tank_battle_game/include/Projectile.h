#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It maintains its position and trajectory
 * and provides methods to update its state and check for collisions.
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
     * @brief Move the projectile along its trajectory
     * 
     * Updates the projectile's position based on its movement vector.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position represented as a struct with x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

    /**
     * @brief Check if the projectile collides with a target point
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

private:
    // Current position of the projectile
    Position position_;
    
    // Movement direction and speed
    int dx_;
    int dy_;
    static constexpr int SPEED = 5; // Pixels per move call
};

#endif // PROJECTILE_H