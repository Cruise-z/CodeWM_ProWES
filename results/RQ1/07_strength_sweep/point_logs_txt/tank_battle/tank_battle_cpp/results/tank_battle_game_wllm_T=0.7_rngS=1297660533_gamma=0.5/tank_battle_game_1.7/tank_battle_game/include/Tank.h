#ifndef TANK_H
#define TANK_H

/**
 * @brief Simple structure to represent a 2D point
 */
struct Point2D {
    float x;  ///< X coordinate
    float y;  ///< Y coordinate
    
    /**
     * @brief Default constructor initializes to (0, 0)
     */
    Point2D() : x(0.0f), y(0.0f) {}
    
    /**
     * @brief Constructor with explicit coordinates
     * @param x_val X coordinate
     * @param y_val Y coordinate
     */
    Point2D(float x_val, float y_val) : x(x_val), y(y_val) {}
};

/**
 * @brief Tank entity class representing the player's tank
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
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
    void move(float x, float y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Point2D Current position of the tank
     */
    Point2D get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * This method would typically create a new projectile at the tank's
     * current location and set its initial direction.
     * 
     * @return Point2D Position where projectile was fired from
     */
    Point2D fire() const;

private:
    Point2D position_;  ///< Current position of the tank
};

#endif // TANK_H