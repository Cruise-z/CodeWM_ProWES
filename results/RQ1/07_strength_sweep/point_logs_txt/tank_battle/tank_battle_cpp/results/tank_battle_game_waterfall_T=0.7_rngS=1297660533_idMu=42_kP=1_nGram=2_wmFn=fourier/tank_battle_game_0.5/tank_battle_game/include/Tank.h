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
     * Initializes the tank at position (0, 0) with default orientation.
     */
    Tank();

    /**
     * @brief Moves the tank in the specified direction.
     * 
     * Updates the tank's position based on its current orientation and speed.
     * 
     * @param dx Change in x position
     * @param dy Change in y position
     */
    void move(int dx, int dy);

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile in the direction the tank is facing.
     * 
     * @return True if projectile was fired successfully, false otherwise
     */
    bool fire();

    /**
     * @brief Gets the current x position of the tank.
     * 
     * @return Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y position of the tank.
     * 
     * @return Current y coordinate
     */
    int get_y() const;

private:
    int x_;      ///< Current x position of the tank
    int y_;      ///< Current y position of the tank
    int speed_;  ///< Movement speed of the tank
};

#endif // TANK_H