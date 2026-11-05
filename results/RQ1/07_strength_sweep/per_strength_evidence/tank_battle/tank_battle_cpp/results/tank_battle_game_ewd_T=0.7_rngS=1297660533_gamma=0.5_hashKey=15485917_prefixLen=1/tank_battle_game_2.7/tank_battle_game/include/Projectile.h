/*
 * Projectile.h
 *
 * This header file defines the interface for the Projectile class.
 * The Projectile class represents a projectile entity in the game with movement and collision detection capabilities.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 *
 * This class encapsulates the behavior of a projectile including its position,
 * movement trajectory, and collision detection functionality.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     *
     * @param start_x Initial x-coordinate of the projectile
     * @param start_y Initial y-coordinate of the projectile
     * @param target_x X-coordinate of the target
     * @param target_y Y-coordinate of the target
     */
    Projectile(int start_x, int start_y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile along its trajectory
     *
     * This method updates the projectile's position based on its trajectory
     * towards the target position.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target
     *
     * @param target Tank object to check collision against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const class Tank& target) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     *
     * @return int Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     *
     * @return int Current y-coordinate
     */
    int get_y() const;

private:
    // Projectile's current position
    int x_;
    int y_;
    
    // Target position
    int target_x_;
    int target_y_;
    
    // Movement step size
    static constexpr int kStepSize = 1;
};

#endif // PROJECTILE_H