#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It maintains its position and provides
 * methods to interact with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Destroys the Projectile instance.
     */
    ~Projectile();

    /**
     * @brief Moves the projectile by the specified offsets.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Checks if this projectile collides with a given tank.
     * 
     * @param tank The tank to check collision against
     * @return true if the projectile and tank are close enough to collide, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile
     */
    int get_y() const;

private:
    int x_; ///< The x-coordinate of the projectile
    int y_; ///< The y-coordinate of the projectile
};

#endif // PROJECTILE_H