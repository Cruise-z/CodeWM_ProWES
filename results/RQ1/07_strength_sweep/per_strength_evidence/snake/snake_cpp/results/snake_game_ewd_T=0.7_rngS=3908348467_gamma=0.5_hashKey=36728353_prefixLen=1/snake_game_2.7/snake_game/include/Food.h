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
    explicit Food(const Map& map);
    ~Food() = default;
    
    /**
     * Generates new food at a random position on the map
     * @param exclude_positions Positions to avoid when generating food
     */
    void generate(const std::vector<Position>& exclude_positions = {});
    
    /**
     * Consumes the food and returns its type
     * @return Food type that was consumed
     */
    FoodType consume();
    
    /**
     * Gets the current position of the food
     * @return Position of the food
     */
    Position getPosition() const;
    
    /**
     * Sets the position of the food
     * @param pos New food position
     */
    void setPosition(const Position& pos);
    
    /**
     * Checks if food is currently present on the map
     * @return True if food exists, false otherwise
     */
    bool isEmpty() const;

private:
    Position position_;
    FoodType type_;
    const Map& map_;  // Reference to map for boundary checks
    
    /**
     * Checks if a given position is valid (within map bounds)
     * @param pos Position to check
     * @return True if position is valid, false otherwise
     */
    bool isValidPosition(const Position& pos) const;
};

#endif // FOOD_H