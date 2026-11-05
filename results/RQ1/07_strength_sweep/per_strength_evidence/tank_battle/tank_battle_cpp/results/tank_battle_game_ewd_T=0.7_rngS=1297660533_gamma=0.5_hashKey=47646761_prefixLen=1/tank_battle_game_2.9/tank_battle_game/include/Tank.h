#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It tracks the tank's position and orientation.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the specified position.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the tank by one unit in its current direction.
     * 
     * This method updates the tank's position based on its current direction.
     * For simplicity, this implementation assumes movement in the positive x direction.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile object that starts at the tank's
     * position and moves in the tank's current direction.
     * 
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return Current x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return Current y-coordinate
     */
    float get_y() const;

private:
    float x_; ///< Current x-coordinate of the tank
    float y_; ///< Current y-coordinate of the tank
};

#endif // TANK_H