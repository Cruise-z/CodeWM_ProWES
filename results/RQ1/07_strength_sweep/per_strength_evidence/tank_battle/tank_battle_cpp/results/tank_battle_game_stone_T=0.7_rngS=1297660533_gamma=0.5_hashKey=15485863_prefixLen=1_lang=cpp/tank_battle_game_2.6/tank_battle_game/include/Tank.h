#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and movement capabilities. It provides methods for moving the tank and
 * firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the specified position
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Moves the tank by the specified offset
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fires a projectile from the tank's current position
     * 
     * @param direction_x The x-component of the projectile's direction vector
     * @param direction_y The y-component of the projectile's direction vector
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire(int direction_x, int direction_y);

    /**
     * @brief Gets the current x-coordinate of the tank
     * 
     * @return The x-coordinate of the tank
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank
     * 
     * @return The y-coordinate of the tank
     */
    int get_y() const;

private:
    int x_; ///< The x-coordinate of the tank's position
    int y_; ///< The y-coordinate of the tank's position
};

#endif // TANK_H