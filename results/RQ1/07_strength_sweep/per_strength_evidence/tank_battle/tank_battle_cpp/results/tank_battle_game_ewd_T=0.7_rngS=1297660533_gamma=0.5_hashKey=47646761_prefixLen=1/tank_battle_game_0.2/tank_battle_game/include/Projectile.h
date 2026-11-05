#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection capabilities. Projectiles are fired by tanks and
 * can collide with other game entities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * Updates the projectile's position based on its current trajectory
     */
    void move();

    /**
     * @brief Check collision with a tank
     * 
     * Determines if this projectile has collided with the specified tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return int X-coordinate of the projectile
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return int Y-coordinate of the projectile
     */
    int get_y() const;

private:
    // Current position of the projectile
    int x_;
    int y_;
};

#endif // PROJECTILE_H