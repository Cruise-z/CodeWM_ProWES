#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method handles the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check for collision with another entity
     * 
     * @param other The entity to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool checkCollision(const Tank& other) const;

    /**
     * @brief Set the projectile's position
     * 
     * @param x X coordinate of the projectile's position
     * @param y Y coordinate of the projectile's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the projectile's position
     * 
     * @param x Reference to store the X coordinate
     * @param y Reference to store the Y coordinate
     */
    void getPosition(float& x, float& y) const;

private:
    // Projectile's current position
    float x_;
    float y_;
};

#endif // PROJECTILE_H