#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool checkCollision(const class Tank& tank) const;

    /**
     * @brief Get the current x position of the projectile
     * 
     * @return int X coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y position of the projectile
     * 
     * @return int Y coordinate
     */
    int getY() const;

    /**
     * @brief Set the position of the projectile
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    void setPosition(int x, int y);

private:
    int x_; ///< X coordinate of the projectile
    int y_; ///< Y coordinate of the projectile
};

#endif // PROJECTILE_H