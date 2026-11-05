#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * @param initial_position The starting x-coordinate of the projectile
     */
    explicit Projectile(int initial_position);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one unit forward
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * @return The x-coordinate of the projectile's position
     */
    int get_position() const;

    /**
     * @brief Check if the projectile collides with an object at the specified position
     * @param target_position The x-coordinate of the target object
     * @return True if there is a collision, false otherwise
     */
    bool check_collision(int target_position) const;

private:
    int position_;  ///< The x-coordinate of the projectile's position
};

#endif // PROJECTILE_H