#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Simple structure to represent a 2D position
 */
struct Position {
    float x;
    float y;
};

/**
 * @brief Projectile entity representing a game projectile
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Change in x coordinate per move
     * @param dy Change in y coordinate per move
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Move the projectile according to its velocity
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
     * @param tank Tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const class Tank& tank) const;

private:
    Position position_;  ///< Current position of the projectile
    Position velocity_;  ///< Velocity vector of the projectile
};

#endif // PROJECTILE_H