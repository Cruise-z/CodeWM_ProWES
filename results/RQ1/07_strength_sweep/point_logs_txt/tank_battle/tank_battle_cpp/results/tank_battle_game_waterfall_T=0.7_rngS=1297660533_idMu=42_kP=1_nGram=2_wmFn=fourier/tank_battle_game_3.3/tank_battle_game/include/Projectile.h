#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"
#include <memory>

struct Position {
    float x;
    float y;
};

class Projectile {
private:
    Position position_;

public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    explicit Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank Tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const Tank& tank) const;
};

#endif // PROJECTILE_H