#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * This class encapsulates the behavior of a tank including movement and firing.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the specified position.
     * 
     * @param x The initial x-coordinate of the tank.
     * @param y The initial y-coordinate of the tank.
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the tank by the specified delta values.
     * 
     * @param dx The change in x-coordinate.
     * @param dy The change in y-coordinate.
     */
    void move(float dx, float dy);

    /**
     * @brief Fires a projectile from the tank's position.
     * 
     * @return A new Projectile object fired from this tank.
     */
    class Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate.
     */
    float get_y() const;

private:
    float x_; ///< The x-coordinate of the tank.
    float y_; ///< The y-coordinate of the tank.
};

#endif // TANK_H