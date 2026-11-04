#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including
 * movement and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at position (0, 0).
     */
    Tank();

    /**
     * @brief Constructs a new Tank instance at the specified position.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A struct containing the x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

private:
    Position position_;  ///< The current position of the tank
};

#endif // TANK_H