#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 *        Handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * @return Position as a struct with x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    Position position_;
};

#endif // TANK_H