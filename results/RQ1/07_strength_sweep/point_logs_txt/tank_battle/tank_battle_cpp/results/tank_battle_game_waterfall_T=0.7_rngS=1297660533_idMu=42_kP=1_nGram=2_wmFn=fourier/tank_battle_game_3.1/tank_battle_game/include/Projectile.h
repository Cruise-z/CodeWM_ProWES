#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx X velocity component
     * @param dy Y velocity component
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Move the projectile according to its velocity
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position as a struct with x and y coordinates
     */
    struct Position {
        float x;
        float y;
    };
    Position get_position() const;

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    Position position_;
    Position velocity_;
};

#endif // PROJECTILE_H