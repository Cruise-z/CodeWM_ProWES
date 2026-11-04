#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default position and state.
     */
    Projectile();

    /**
     * @brief Moves the projectile to a new position.
     * 
     * This method updates the projectile's position based on game logic.
     */
    void move();

    /**
     * @brief Checks for collision with a tank.
     * 
     * Determines whether the projectile has collided with the given tank.
     * 
     * @param tank The tank to check collision against.
     * @return true if there is a collision, false otherwise.
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Sets the position of the projectile.
     * 
     * @param x The x-coordinate of the projectile's position.
     * @param y The y-coordinate of the projectile's position.
     */
    void setPosition(int x, int y);

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile's position.
     */
    int getX() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile's position.
     */
    int getY() const;

private:
    int x_;  ///< The x-coordinate of the projectile's position.
    int y_;  ///< The y-coordinate of the projectile's position.
};

#endif // PROJECTILE_H