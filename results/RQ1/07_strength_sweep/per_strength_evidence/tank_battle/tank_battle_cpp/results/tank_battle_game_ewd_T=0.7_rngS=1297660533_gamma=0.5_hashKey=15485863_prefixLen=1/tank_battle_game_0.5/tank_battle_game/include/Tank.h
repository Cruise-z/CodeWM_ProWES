#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the specified position
     * @param x The x-coordinate of the tank's initial position
     * @param y The y-coordinate of the tank's initial position
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the tank by the specified offset
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Fires a projectile from the tank
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank
     * @return The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank
     * @return The y-coordinate
     */
    float get_y() const;

private:
    float x_;  ///< The x-coordinate of the tank's position
    float y_;  ///< The y-coordinate of the tank's position
};

#endif // TANK_H