#ifndef TANK_H
#define TANK_H

/**
 * @brief Structure representing a 2D point coordinate.
 */
struct Point {
    int x;  ///< X coordinate
    int y;  ///< Y coordinate
    
    /**
     * @brief Default constructor initializes coordinates to zero.
     */
    Point() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x_val X coordinate value
     * @param y_val Y coordinate value
     */
    Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/**
 * @brief Forward declaration of Projectile class.
 */
class Projectile;

/**
 * @brief Tank entity class representing the player's tank in the game.
 * 
 * The Tank class handles the movement and firing behaviors of the tank entity.
 * It maintains its position and can create projectiles when fired.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at origin (0, 0).
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @return Pointer to the newly created Projectile object
     */
    Projectile* fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return Current position as a Point structure
     */
    Point get_position() const;

private:
    Point position_;  ///< Current position of the tank
};

#endif // TANK_H