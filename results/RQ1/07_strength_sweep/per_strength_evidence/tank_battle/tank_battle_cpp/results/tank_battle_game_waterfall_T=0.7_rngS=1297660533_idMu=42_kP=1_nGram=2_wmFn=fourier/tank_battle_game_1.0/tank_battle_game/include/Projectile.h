#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game entity that moves and can detect collisions
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Set the projectile's position directly
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    void set_position(int x, int y);

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * @param other The other projectile to check against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Get the projectile's current x position
     * 
     * @return int Current x position
     */
    int get_x() const;

    /**
     * @brief Get the projectile's current y position
     * 
     * @return int Current y position
     */
    int get_y() const;

private:
    // Private member variables to store projectile's position
    int x_;
    int y_;
};

#endif // PROJECTILE_H