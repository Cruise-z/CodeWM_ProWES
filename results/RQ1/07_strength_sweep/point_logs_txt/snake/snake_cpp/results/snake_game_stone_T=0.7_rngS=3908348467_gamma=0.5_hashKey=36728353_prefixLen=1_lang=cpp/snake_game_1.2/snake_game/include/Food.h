#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <cstdlib>
#include <ctime>

struct Position;

class Food {
public:
    explicit Food();
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    /**
     * Generates food at a random position on the map
     * @param map Reference to the game map
     */
    void generate(const Map& map);
    
    /**
     * Consumes the food (typically called when snake eats it)
     */
    void consume();
    
    /**
     * Gets the current position of the food
     * @return Food position
     */
    Position getPosition() const;
    
    /**
     * Checks if food is currently available
     * @return True if food exists, false otherwise
     */
    bool isAvailable() const;
    
    /**
     * Sets the position of the food
     * @param pos New position
     */
    void setPosition(const Position& pos);

private:
    Position position_;
    bool available_;
};

#endif // FOOD_H