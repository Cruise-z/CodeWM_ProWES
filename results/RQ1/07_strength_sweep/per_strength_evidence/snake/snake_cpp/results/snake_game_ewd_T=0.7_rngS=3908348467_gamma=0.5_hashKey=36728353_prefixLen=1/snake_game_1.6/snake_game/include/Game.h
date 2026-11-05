#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game lifecycle by coordinating all game components.
 * 
 * The Game class serves as the central coordinator, managing the interaction
 * between the Snake, Food, Map, and Rules components to drive the game state
 * forward according to defined rules.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object.
     * 
     * Initializes all game components including Snake, Food, Map, and Rules.
     */
    Game();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the game lifecycle by repeatedly updating game state,
     * checking for collisions, handling food consumption, and rendering
     * the current game view until the game ends.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the game's snake entity
    Food& food_;        ///< Reference to the game's food entity  
    Map& map_;          ///< Reference to the game's map boundary
    Rules& rules_;      ///< Reference to the game's rule engine
    
    /**
     * @brief Update the game state based on current conditions.
     * 
     * This method checks for collisions, processes food consumption,
     * and updates the overall game state accordingly.
     */
    void updateGameState();
    
    /**
     * @brief Render the current game state.
     * 
     * Draws the current state of the game including the snake, food, and map.
     */
    void render();
};

#endif // GAME_H