#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x position
     * @param y Initial y position
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile by specified offsets
     * 
     * @param dx Change in x position
     * @param dy Change in y position
     */
    void move(int dx, int dy);

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Get the current x position of the projectile
     * 
     * @return int X position
     */
    int get_x() const;

    /**
     * @brief Get the current y position of the projectile
     * 
     * @return int Y position
     */
    int get_y() const;

private:
    int x_;  ///< Current x position
    int y_;  ///< Current y position
};

#endif // PROJECTILE_H