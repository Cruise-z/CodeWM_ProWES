#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Simple structure to represent a 2D point
 */
struct Point {
    int x;  ///< X coordinate
    int y;  ///< Y coordinate
    
    /**
     * @brief Default constructor
     */
    Point() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates
     * @param x_val X coordinate
     * @param y_val Y coordinate
     */
    Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/**
 * @brief Projectile entity class
 * 
 * This class represents a projectile in the game with position and movement capabilities.
 * It also handles collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step forward
     * 
     * The projectile moves upward by default (positive y direction)
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Point Current position of the projectile
     */
    Point get_position() const;

    /**
     * @brief Check if the projectile collides with a given point
     * 
     * @param x X coordinate to check collision against
     * @param y Y coordinate to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(int x, int y) const;

private:
    Point position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H