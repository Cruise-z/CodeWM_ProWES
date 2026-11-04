#ifndef TANK_H
#define TANK_H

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
 * @brief Tank entity class
 * 
 * This class represents a tank in the game with position and movement capabilities.
 * It also handles firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Point Current position of the tank
     */
    Point get_position() const;

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    Point position_;  ///< Current position of the tank
};

#endif // TANK_H