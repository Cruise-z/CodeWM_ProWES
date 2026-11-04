#ifndef FOOD_H
#define FOOD_H

#include <cstdint>
#include "Map.h"

// Forward declaration to avoid circular dependency
class Map;

enum class FoodType : uint8_t {
    NORMAL,
    SPECIAL
};

struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Food {
public:
    /**
     * Constructs a food item
     * @param map Reference to the game map for boundary checks
     */
    explicit Food(const Map& map);
    
    ~Food() = default;
    
    /**
     * Generates new food at a random position on the map
     */
    void generate();
    
    /**
     * Consumes the food (removes it from the map)
     */
    void consume();
    
    /**
     * Checks if food is currently active (exists on the map)
     * @return True if food exists, false otherwise
     */
    bool isActive() const;
    
    /**
     * Gets the current position of the food
     * @return Position of the food
     */
    Position getPosition() const;
    
    /**
     * Sets the position of the food
     * @param pos New position for the food
     */
    void setPosition(const Position& pos);
    
    /**
     * Gets the type of the food
     * @return Food type
     */
    FoodType getType() const;

private:
    Position position_;
    bool active_;
    const Map& map_;
    FoodType type_;
};

#endif // FOOD_H