#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at a given position
     * 
     * @param x The initial x coordinate
     * @param y The initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile forward
     * 
     * This method updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position The current position of the projectile
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x The x coordinate of the target
     * @param target_y The y coordinate of the target
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision(int target_x, int target_y);

private:
    // Current position of the projectile
    Position position_;
};

#endif // PROJECTILE_H