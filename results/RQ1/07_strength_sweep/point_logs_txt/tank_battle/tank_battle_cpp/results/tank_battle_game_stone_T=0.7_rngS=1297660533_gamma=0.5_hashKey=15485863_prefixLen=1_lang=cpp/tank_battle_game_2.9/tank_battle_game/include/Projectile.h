#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param dx Direction vector x-component
     * @param dy Direction vector y-component
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Moves the projectile according to its direction vector
     * 
     * Updates the projectile's position based on its velocity vector.
     */
    void move();

    /**
     * @brief Checks for collision with a tank
     * 
     * Determines if the projectile has collided with the given tank
     * based on their positions.
     * 
     * @param tank Reference to the tank to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_;      ///< Current x-coordinate of the projectile
    int y_;      ///< Current y-coordinate of the projectile
    int dx_;     ///< Direction vector x-component
    int dy_;     ///< Direction vector y-component
};

#endif // PROJECTILE_H