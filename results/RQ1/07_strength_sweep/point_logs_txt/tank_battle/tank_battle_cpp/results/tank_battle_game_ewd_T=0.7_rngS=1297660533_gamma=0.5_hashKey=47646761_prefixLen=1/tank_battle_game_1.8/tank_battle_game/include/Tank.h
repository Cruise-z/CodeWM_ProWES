#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at position (0, 0)
     */
    Tank();

    /**
     * @brief Moves the tank to a new position
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the tank
     * @return A pair representing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fires a projectile from the tank's current position
     * @return A Projectile object fired from this tank
     */
    class Projectile fire() const;

private:
    std::pair<int, int> position_;
};

#endif // TANK_H