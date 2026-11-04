#ifndef PROJECTILE_H
#define PROJECTILE_H

class Score;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with game objects.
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
     * @brief Moves the projectile one unit in its current direction.
     * 
     * This method updates the projectile's position based on its current direction.
     */
    void move();

    /**
     * @brief Checks for collision with the tank.
     * 
     * Determines if the projectile has collided with the tank and updates
     * the score if a collision occurs.
     * 
     * @param score Reference to the scoring system to update on collision
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(Score& score);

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
    int x_;         ///< Current x-coordinate of the projectile
    int y_;         ///< Current y-coordinate of the projectile
    int direction_; ///< Current direction of the projectile (0-3 representing North, East, South, West)
};

#endif // PROJECTILE_H