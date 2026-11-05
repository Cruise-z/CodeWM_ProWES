#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game loop and coordinates all game components.
 * 
 * The Game class manages the overall game state and delegates tasks to
 * specialized components like Snake, Food, Map, and Rules.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components with their default settings.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * This method controls the flow of the game, including updating game state,
     * handling user input, rendering the game, and checking for game over conditions.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the snake entity
    Food& food_;        ///< Reference to the food entity  
    Map& map_;          ///< Reference to the game map
    Rules& rules_;      ///< Reference to the game rules
};

#endif // GAME_H