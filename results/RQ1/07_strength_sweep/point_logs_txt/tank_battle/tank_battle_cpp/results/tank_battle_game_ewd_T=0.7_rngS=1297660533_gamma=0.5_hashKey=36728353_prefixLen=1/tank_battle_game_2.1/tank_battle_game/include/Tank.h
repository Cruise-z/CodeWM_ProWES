#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     * 
     * Initializes the tank at position 0.
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank by a given distance
     * 
     * @param distance The distance to move the tank (can be positive or negative)
     */
    void move(int distance);

    /**
     * @brief Get the current position of the tank
     * 
     * @return int The x-coordinate position of the tank
     */
    int get_position() const;

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method would typically create a new projectile at the tank's position
     * and set its initial direction/movement.
     */
    void fire();

private:
    int position_;  ///< The x-coordinate position of the tank
};

#endif // TANK_H