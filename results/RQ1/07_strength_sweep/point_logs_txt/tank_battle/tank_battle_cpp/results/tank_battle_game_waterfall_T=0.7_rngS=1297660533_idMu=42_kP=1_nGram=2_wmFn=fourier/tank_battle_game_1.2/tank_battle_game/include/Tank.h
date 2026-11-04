#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank entity representing a game tank with movement and firing capabilities
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object with default position (0, 0)
     */
    Tank();

    /**
     * @brief Set the position of the tank
     * @param x X coordinate
     * @param y Y coordinate
     */
    void set_position(int x, int y);

    /**
     * @brief Get the current position of the tank
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Move the tank in a given direction
     * @param dx Change in X coordinate
     * @param dy Change in Y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    std::pair<int, int> position_;
};

#endif // TANK_H