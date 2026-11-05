#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents the position of an entity in 2D space.
 */
struct Position {
    int x;  //!< X coordinate
    int y;  //!< Y coordinate
    
    /**
     * @brief Default constructor initializes position to (0, 0).
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x_initial Initial X coordinate
     * @param y_initial Initial Y coordinate
     */
    Position(int x_initial, int y_initial) : x(x_initial), y(y_initial) {}
};

class Projectile;  //!< Forward declaration

/**
 * @brief Tank entity that can move and fire projectiles.
 * 
 * The Tank class represents a game entity that can move around the battlefield
 * and fire projectiles at targets.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0).
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position.
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return Position Current position of the tank
     */
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    Projectile* fire();

private:
    Position position_;  //!< Current position of the tank
};

#endif // TANK_H