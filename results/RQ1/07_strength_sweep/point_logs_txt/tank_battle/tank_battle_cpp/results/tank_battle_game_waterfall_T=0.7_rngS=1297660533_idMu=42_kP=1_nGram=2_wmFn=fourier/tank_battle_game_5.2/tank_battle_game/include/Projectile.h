#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 *        Handles projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at a given position
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Move the projectile one step forward
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * @return Position as a struct with x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    Position get_position() const;

    /**
     * @brief Check if this projectile has collided with a tank
     * @param tank The tank to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    Position position_;
};

#endif // PROJECTILE_H