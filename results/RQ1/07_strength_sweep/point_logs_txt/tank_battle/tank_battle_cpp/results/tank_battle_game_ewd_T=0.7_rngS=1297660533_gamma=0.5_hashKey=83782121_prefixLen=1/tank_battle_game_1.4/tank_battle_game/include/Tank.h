#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank
     * 
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's current position.
     */
    void fire();

    /**
     * @brief Set the tank's position
     * 
     * @param x X coordinate of the tank's position
     * @param y Y coordinate of the tank's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the tank's position
     * 
     * @param x Reference to store the X coordinate
     * @param y Reference to store the Y coordinate
     */
    void getPosition(float& x, float& y) const;

private:
    // Tank's current position
    float x_;
    float y_;
};

#endif // TANK_H