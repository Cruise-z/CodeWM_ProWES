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
     * @param x The x coordinate to move to
     * @param y The y coordinate to move to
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
    int x_;  ///< Current x position of the projectile
    int y_;  ///< Current y position of the projectile
};

#endif // PROJECTILE_H