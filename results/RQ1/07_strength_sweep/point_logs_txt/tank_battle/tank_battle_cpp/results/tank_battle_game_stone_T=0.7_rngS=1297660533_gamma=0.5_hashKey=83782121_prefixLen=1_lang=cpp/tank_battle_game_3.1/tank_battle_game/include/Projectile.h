#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with tanks.
 */
class Tank;  // Forward declaration

class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(int x, int y);

    /**
     * @brief Moves the projectile towards its target.
     * 
     * Updates the projectile's position based on its trajectory.
     */
    void move();

    /**
     * @brief Checks if the projectile collides with a tank.
     * 
     * @param tank The tank to check collision against
     * @return True if the projectile collides with the tank, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< The x-coordinate of the projectile
    int y_;  ///< The y-coordinate of the projectile
    int target_x_;  ///< The target x-coordinate
    int target_y_;  ///< The target y-coordinate
    static constexpr int SPEED_ = 5;  ///< Movement speed of the projectile
};

#endif // PROJECTILE_H