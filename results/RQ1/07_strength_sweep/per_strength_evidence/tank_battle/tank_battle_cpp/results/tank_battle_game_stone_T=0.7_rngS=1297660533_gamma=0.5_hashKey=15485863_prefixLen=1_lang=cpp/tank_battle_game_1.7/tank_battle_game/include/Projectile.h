#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

// Forward declaration of Tank class
class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior and state of a projectile,
 * including its position and movement dynamics.
 */
class Projectile {
public:
    /**
     * @brief Structure representing a 2D point.
     */
    struct Point {
        int x;  ///< X coordinate
        int y;  ///< Y coordinate
        
        /**
         * @brief Default constructor initializes point to (0, 0).
         */
        Point() : x(0), y(0) {}
        
        /**
         * @brief Constructor with explicit coordinates.
         * 
         * @param x_initial Initial X coordinate
         * @param y_initial Initial Y coordinate
         */
        Point(int x_initial, int y_initial) : x(x_initial), y(y_initial) {}
    };

    /**
     * @brief Constructs a new Projectile object at a specified position.
     * 
     * @param x_initial Initial X coordinate
     * @param y_initial Initial Y coordinate
     */
    Projectile(int x_initial, int y_initial);

    /**
     * @brief Destroys the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Checks for collision with another object.
     * 
     * @param other_position Position to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(const Point& other_position) const;

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return Current position as a Point structure
     */
    Point get_position() const;

private:
    Point position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H