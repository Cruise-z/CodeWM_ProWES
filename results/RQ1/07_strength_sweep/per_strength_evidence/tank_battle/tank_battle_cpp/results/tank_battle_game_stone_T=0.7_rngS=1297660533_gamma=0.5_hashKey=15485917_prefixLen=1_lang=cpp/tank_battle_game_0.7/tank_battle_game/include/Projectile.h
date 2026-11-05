#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection within the game environment.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param direction Angle in degrees
     */
    Projectile(int x = 0, int y = 0, int direction = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile in the game world
     * 
     * This method updates the projectile's position based on its velocity
     * and direction, handling movement within game boundaries.
     */
    void move();

    /**
     * @brief Check for collision with other game entities
     * 
     * This method determines if the projectile has collided with any
     * obstacles or targets in the game world.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the current x position of the projectile
     * 
     * @return int x position
     */
    int get_x() const;

    /**
     * @brief Get the current y position of the projectile
     * 
     * @return int y position
     */
    int get_y() const;

    /**
     * @brief Check if the projectile is active (not expired or destroyed)
     * 
     * @return true if active, false otherwise
     */
    bool is_active() const;

private:
    // Projectile position and state variables
    int x_position_;
    int y_position_;
    int direction_;  // Angle in degrees
    bool is_active_;
    static const int SPEED = 5;  // Pixels per move
    static const int MAX_DISTANCE = 500;  // Maximum travel distance
    int distance_traveled_;
};

#endif // PROJECTILE_H