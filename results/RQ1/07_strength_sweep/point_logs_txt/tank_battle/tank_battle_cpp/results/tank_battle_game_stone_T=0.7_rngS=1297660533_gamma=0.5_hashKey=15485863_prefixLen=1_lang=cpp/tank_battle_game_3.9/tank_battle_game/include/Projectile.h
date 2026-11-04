#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including:
 * - Position tracking
 * - Movement capabilities
 * - Collision detection with tanks
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param dx Change in x-coordinate per movement step
     * @param dy Change in y-coordinate per movement step
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Moves the projectile by its velocity vector
     */
    void move();

    /**
     * @brief Checks for collision with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x-coordinate of the projectile
    int y_;  ///< Current y-coordinate of the projectile
    int dx_; ///< Change in x-coordinate per movement step
    int dy_; ///< Change in y-coordinate per movement step
};

#endif // PROJECTILE_H