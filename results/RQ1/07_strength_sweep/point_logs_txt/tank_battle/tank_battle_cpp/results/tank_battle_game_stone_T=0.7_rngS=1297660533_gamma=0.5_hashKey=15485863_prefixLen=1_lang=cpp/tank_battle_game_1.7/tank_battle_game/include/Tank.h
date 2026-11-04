#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration of Projectile class
class Projectile;

/**
 * @brief Represents a tank entity in the game.
 * 
 * This class encapsulates the behavior and state of a tank,
 * including its position and ability to fire projectiles.
 */
class Tank {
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
     * @brief Constructs a new Tank object at origin (0, 0).
     */
    Tank();

    /**
     * @brief Destroys the Tank object.
     */
    ~Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the current tank position.
     * 
     * @return Unique pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return Current position as a Point structure
     */
    Point get_position() const;

private:
    Point position_;  ///< Current position of the tank
};

#endif // TANK_H