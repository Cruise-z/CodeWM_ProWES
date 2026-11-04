#ifndef TANK_H
#define TANK_H

/**
 * @brief Simple structure to represent a 2D point
 */
struct Point {
    int x;
    int y;
};

/**
 * @brief Tank entity class
 * 
 * This class represents a tank in the game. It handles tank movement
 * and firing functionality.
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
     * @param x X coordinate of the new position
     * @param y Y coordinate of the new position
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
    // Current position of the tank
    Point position_;
};

#endif // TANK_H