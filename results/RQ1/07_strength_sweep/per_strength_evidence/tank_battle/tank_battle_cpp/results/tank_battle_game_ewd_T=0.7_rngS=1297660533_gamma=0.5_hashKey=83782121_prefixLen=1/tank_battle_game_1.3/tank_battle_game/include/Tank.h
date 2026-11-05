#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * This method updates the tank's position based on game logic.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile from the current tank position.
     */
    void fire();

    /**
     * @brief Sets the position of the tank.
     * 
     * @param x The x-coordinate of the tank's position.
     * @param y The y-coordinate of the tank's position.
     */
    void setPosition(int x, int y);

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank's position.
     */
    int getX() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank's position.
     */
    int getY() const;

private:
    int x_;  ///< The x-coordinate of the tank's position.
    int y_;  ///< The y-coordinate of the tank's position.
};

#endif // TANK_H