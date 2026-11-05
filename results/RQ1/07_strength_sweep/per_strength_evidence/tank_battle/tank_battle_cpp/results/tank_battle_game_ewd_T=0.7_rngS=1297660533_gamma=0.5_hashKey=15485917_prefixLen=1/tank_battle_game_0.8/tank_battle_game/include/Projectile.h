#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides an interface for interacting
 * with the projectile's state and actions within the game engine.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate of the projectile
     * @param y Initial y coordinate of the projectile
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method handles the projectile's movement logic. The implementation
     * should define how the projectile moves within the game world.
     */
    void move();

    /**
     * @brief Check for collision with other objects
     * 
     * This method determines if the projectile has collided with any other
     * game entities such as tanks or obstacles.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int The x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int The y coordinate
     */
    int get_y() const;

private:
    // Projectile position and state variables
    int x_;      ///< X coordinate of the projectile's position
    int y_;      ///< Y coordinate of the projectile's position
    bool active_;///< Whether the projectile is currently active and in play
};

#endif // PROJECTILE_H