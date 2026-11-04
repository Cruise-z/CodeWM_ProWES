#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position
     * @param x The x-coordinate of the projectile's position
     * @param y The y-coordinate of the projectile's position
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Moves the projectile by one unit in the specified direction
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx = 0, int dy = 0);

    /**
     * @brief Checks if this projectile collides with a given tank
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * @return The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * @return The y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< The x-coordinate of the projectile's position
    int y_;  ///< The y-coordinate of the projectile's position
};

#endif // PROJECTILE_H