#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if the snake has collided with itself or the wall
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Maximum allowed game ticks before game over (for demonstration purposes)
    static constexpr std::int32_t MAX_GAME_TICKS = 10000;
    
    // Current game tick counter
    std::int32_t game_ticks_;
};

#endif // RULES_H