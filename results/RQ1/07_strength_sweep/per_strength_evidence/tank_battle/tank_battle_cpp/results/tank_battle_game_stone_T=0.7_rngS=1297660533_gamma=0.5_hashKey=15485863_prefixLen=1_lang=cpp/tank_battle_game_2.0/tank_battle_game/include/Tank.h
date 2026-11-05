#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position,
 * movement capabilities, and firing mechanism.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Destroys the Tank object.
     */
    ~Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The x-coordinate of the new position.
     * @param y The y-coordinate of the new position.
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A struct containing the x and y coordinates of the tank's position.
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

private:
    // Current position of the tank
    Position position_;
};

#endif // TANK_H