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
 * This class represents a tank in the game with position, movement capabilities,
 * and firing functionality. It encapsulates the behavior of a tank entity.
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
     * @brief Get the current position of the tank
     * 
     * @return Point representing the tank's position
     */
    Point get_position() const;

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    // Current position of the tank
    Point position_;
};

#endif // TANK_H