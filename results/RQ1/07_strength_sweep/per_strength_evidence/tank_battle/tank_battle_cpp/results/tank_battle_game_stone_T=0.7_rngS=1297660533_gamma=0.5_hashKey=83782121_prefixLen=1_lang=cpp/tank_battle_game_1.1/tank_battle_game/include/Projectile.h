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
 * This class represents a projectile in the game. It handles projectile movement
 * and collision detection functionality.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at a given position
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
     * @brief Move the projectile one step forward
     * 
     * The projectile moves upward (increasing y coordinate) by one unit each time
     * this function is called.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true If the projectile's current position matches the target position
     * @return false If the projectile's current position does not match the target position
     */
    bool check_collision(int target_x, int target_y) const;

private:
    Position position_;
};

#endif // PROJECTILE_H