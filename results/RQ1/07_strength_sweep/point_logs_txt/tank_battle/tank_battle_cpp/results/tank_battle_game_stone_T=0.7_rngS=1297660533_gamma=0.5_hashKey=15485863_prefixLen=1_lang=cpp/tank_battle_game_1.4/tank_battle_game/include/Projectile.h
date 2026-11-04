#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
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
    int x_;
    int y_;
};

#endif // PROJECTILE_H