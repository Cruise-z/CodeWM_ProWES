#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including its position, movement capabilities, and firing mechanism.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the origin.
     */
    Tank();

    /**
     * @brief Constructs a new Tank object at the specified position.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(float x, float y);

    /**
     * @brief Moves the tank in the specified direction.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @return A new Projectile object fired from the tank
     */
    class Projectile fire() const;

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank
     */
    float get_y() const;

private:
    float x_;  ///< The x-coordinate of the tank
    float y_;  ///< The y-coordinate of the tank
};

#endif // TANK_H