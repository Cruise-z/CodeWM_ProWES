#ifndef RULES_H
#define RULES_H

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

// Type alias for game state
enum class GameState {
    RUNNING,
    GAME_OVER
};

// Rules class encapsulates all game rules and state transitions
class Rules {
public:
    // Constructor initializes the rules with references to game components
    Rules(const Snake& snake, const Food& food, const Map& map);
    
    // Check if the snake has collided with the boundaries or itself
    bool check_collision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed the food
    bool check_food_consumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    GameState update_game_state(const Snake& snake, const Food& food, const Map& map) const;
    
    // Get the current game state
    GameState get_game_state() const;
    
    // Reset the game state to running
    void reset_game_state();

private:
    // Reference to the snake in the game
    const Snake& snake_;
    
    // Reference to the food in the game
    const Food& food_;
    
    // Reference to the map in the game
    const Map& map_;
    
    // Current game state
    GameState game_state_;
};

#endif // RULES_H