#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game lifecycle by coordinating Snake, Food, Map, and Rules components.
 */
class Game {
public:
    /**
     * @brief Runs the main game loop.
     * 
     * This method initializes the game components and manages the game flow,
     * including updating game state, handling user input, and rendering the game.
     */
    void run();
};

#endif // GAME_H