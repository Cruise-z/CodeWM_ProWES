#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including its position and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin.
     */
    Tank();

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param x The x-coordinate of the new position.
     * @param y The y-coordinate of the new position.
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return A struct containing the x and y coordinates.
     */
    struct Position {
        int x = 0;
        int y = 0;
    };
    
    Position get_position() const;

private:
    Position position_;  ///< Current position of the tank
};

#endif // TANK_H