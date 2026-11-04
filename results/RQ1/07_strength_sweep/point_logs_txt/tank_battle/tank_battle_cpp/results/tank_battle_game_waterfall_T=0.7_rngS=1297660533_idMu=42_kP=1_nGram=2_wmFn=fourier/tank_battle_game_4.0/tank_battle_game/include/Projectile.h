#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game entity that moves and can detect collisions
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Move the projectile to a new position
     * 
     * @param new_x New x coordinate
     * @param new_y New y coordinate
     */
    void move(int new_x, int new_y);

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * @param other The other projectile to check against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const Projectile& other) const;

private:
    int x_;
    int y_;
};

#endif // PROJECTILE_H