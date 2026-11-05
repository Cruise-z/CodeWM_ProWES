#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the specified position
     * @param x The x-coordinate of the tank's position
     * @param y The y-coordinate of the tank's position
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Moves the tank by one unit in the specified direction
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fires a projectile from the tank
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank
     * @return The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank
     * @return The y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< The x-coordinate of the tank's position
    int y_;  ///< The y-coordinate of the tank's position
};

#endif // TANK_H