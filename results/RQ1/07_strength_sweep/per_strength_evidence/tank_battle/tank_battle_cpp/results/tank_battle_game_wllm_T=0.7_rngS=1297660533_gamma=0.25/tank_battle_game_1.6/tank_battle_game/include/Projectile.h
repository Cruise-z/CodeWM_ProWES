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
 * This class represents a projectile in the game. It handles projectile movement
 * and collision detection functionality.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at origin (0, 0)
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step forward
     * 
     * This method updates the projectile's position based on its current direction
     * and speed. For simplicity, we assume upward movement by default.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Point Current position of the projectile
     */
    Point get_position() const;

    /**
     * @brief Check if the projectile has collided with something
     * 
     * This method determines whether the projectile has hit a target or boundary.
     * For now, it returns false as no collision logic is implemented.
     * 
     * @return true If collision occurred
     * @return false If no collision occurred
     */
    bool check_collision() const;

private:
    // Current position of the projectile
    Point position_;
};

#endif // PROJECTILE_H