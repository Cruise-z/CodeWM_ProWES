#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents the position of an entity in 2D space.
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at position (0, 0).
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return The current position of the tank.
     */
    Position get_position() const;

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    Position position_;
};

#endif // TANK_H