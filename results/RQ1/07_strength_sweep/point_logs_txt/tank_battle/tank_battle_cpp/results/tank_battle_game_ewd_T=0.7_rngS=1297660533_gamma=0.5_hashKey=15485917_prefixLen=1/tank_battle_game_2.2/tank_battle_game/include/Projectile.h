/*
 * Projectile.h
 * 
 * This header file declares the Projectile class which represents a projectile entity in the game.
 * It encapsulates the behavior of projectile movement and collision detection.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param target_x Target x-coordinate
     * @param target_y Target y-coordinate
     */
    Projectile(int x, int y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     */
    void move();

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

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target The target tank to check collision against
     * @return true If collision occurred
     * @return false If no collision occurred
     */
    bool check_collision(const class Tank& target) const;

private:
    int x_;           ///< Current x-coordinate of the projectile
    int y_;           ///< Current y-coordinate of the projectile
    int target_x_;    ///< Target x-coordinate
    int target_y_;    ///< Target y-coordinate
    static constexpr int SPEED_ = 1;  ///< Movement speed of the projectile
};

#endif // PROJECTILE_H