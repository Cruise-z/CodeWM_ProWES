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
 * This class represents a projectile in the game with position and movement capabilities.
 * It can move through the game world and detect collisions with tanks.
 */
class Tank; // Forward declaration

class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Move the projectile one step forward
     * 
     * The projectile moves upward (positive y direction) by default.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const Tank& tank) const;

private:
    Position position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H