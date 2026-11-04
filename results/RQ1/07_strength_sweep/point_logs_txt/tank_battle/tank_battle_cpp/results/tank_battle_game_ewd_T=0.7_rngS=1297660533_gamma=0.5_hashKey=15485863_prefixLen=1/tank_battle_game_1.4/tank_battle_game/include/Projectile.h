#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object
     */
    Projectile();

    /**
     * @brief Moves the projectile to a new position
     * 
     * @param x The x-coordinate of the new position
     * @param y The y-coordinate of the new position
     */
    void move(int x, int y);

    /**
     * @brief Checks if this projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    int x_;  ///< X coordinate of the projectile's position
    int y_;  ///< Y coordinate of the projectile's position
};

#endif // PROJECTILE_H