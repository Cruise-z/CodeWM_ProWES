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
     * @brief Move the projectile forward
     * 
     * This method updates the projectile's position, typically moving it upward
     * by one unit each time it's called.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile has collided with a given position
     * 
     * @param x X coordinate to check collision against
     * @param y Y coordinate to check collision against
     * @return true If the projectile's current position matches the given coordinates
     * @return false If the projectile's current position does not match the given coordinates
     */
    bool check_collision(int x, int y) const;

private:
    Position position_;
};

#endif // PROJECTILE_H