#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position,
 * movement capabilities, and firing mechanism.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Destroys the Tank instance.
     */
    ~Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate of the tank.
     * @param y The new y-coordinate of the tank.
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A pair representing the tank's current (x, y) coordinates.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    int x_; //!< The x-coordinate of the tank's position
    int y_; //!< The y-coordinate of the tank's position
};

#endif // TANK_H