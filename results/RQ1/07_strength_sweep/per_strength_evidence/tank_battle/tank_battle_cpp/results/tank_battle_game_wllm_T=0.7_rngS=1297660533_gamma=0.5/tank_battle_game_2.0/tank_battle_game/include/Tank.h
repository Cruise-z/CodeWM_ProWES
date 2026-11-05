#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * This class encapsulates the behavior and state of a tank,
 * including its position and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the origin.
     * 
     * Initializes the tank at position (0.0f, 0.0f).
     */
    Tank();

    /**
     * @brief Constructs a new Tank instance at a specified position.
     * 
     * @param x The initial X coordinate of the tank
     * @param y The initial Y coordinate of the tank
     */
    Tank(float x, float y);

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A pair representing the tank's current (x, y) coordinates
     */
    std::pair<float, float> get_position() const;

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * This method creates a new projectile at the tank's current location
     * and returns a pointer to it. The caller is responsible for managing
     * the memory of the returned projectile.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    float x_;  ///< Current X coordinate of the tank
    float y_;  ///< Current Y coordinate of the tank
};

#endif // TANK_H