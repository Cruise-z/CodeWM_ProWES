#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including:
 * - Position tracking
 * - Movement towards a target
 * - Collision detection with other entities
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param start_x The initial x-coordinate of the projectile
     * @param start_y The initial y-coordinate of the projectile
     * @param target_x The target x-coordinate for the projectile
     * @param target_y The target y-coordinate for the projectile
     */
    Projectile(int start_x, int start_y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     * 
     * This method updates the projectile's position based on its movement logic
     */
    void move();

    /**
     * @brief Check if the projectile collides with a target entity
     * 
     * @param target_x The x-coordinate of the target entity
     * @param target_y The y-coordinate of the target entity
     * @return true If the projectile and target are at the same position
     * @return false If the projectile and target are at different positions
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return int The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return int The y-coordinate
     */
    int get_y() const;

private:
    int x_;          ///< Current x-coordinate of the projectile
    int y_;          ///< Current y-coordinate of the projectile
    int target_x_;   ///< Target x-coordinate for the projectile
    int target_y_;   ///< Target y-coordinate for the projectile
    static constexpr float SPEED_ = 1.0f;  ///< Movement speed of the projectile
};

#endif // PROJECTILE_H