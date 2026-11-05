#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior and state of a tank,
 * including its position and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0).
     */
    Tank();

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return A pair representing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

private:
    int x_; ///< Current x-coordinate of the tank
    int y_; ///< Current y-coordinate of the tank
};

#endif // TANK_H