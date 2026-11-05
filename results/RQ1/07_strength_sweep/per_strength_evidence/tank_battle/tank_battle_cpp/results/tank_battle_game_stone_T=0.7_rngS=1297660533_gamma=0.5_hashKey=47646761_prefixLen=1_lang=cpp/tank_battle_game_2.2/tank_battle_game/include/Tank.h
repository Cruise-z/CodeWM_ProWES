#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at position (0, 0).
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(float x, float y);

    /**
     * @brief Gets the current position of the tank.
     * @return A pair representing the x and y coordinates.
     */
    std::pair<float, float> get_position() const;

    /**
     * @brief Fires a projectile from the tank.
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    std::pair<float, float> position_;
};

#endif // TANK_H