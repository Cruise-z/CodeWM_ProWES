#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position,
 * movement capabilities, and projectile firing functionality.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param x The x-coordinate of the new position
     * @param y The y-coordinate of the new position
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return A pair representing the tank's current (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    int x_; ///< X-coordinate of the tank's position
    int y_; ///< Y-coordinate of the tank's position
};

#endif // TANK_H