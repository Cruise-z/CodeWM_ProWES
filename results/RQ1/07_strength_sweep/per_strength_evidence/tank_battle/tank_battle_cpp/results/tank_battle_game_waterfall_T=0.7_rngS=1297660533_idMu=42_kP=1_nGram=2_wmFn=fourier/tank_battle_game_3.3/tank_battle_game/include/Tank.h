#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

struct Position {
    float x;
    float y;
};

class Tank {
private:
    Position position_;

public:
    /**
     * @brief Construct a new Tank object at origin
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Position Current position
     */
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return std::unique_ptr<Projectile> Pointer to the fired projectile
     */
    std::unique_ptr<Projectile> fire();
};

#endif // TANK_H