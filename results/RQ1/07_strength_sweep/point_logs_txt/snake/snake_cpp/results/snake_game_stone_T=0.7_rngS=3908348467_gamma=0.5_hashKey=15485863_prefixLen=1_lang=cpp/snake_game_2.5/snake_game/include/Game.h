#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game logic by coordinating Snake, Food, Map, and Rules components.
 */
class Game {
public:
    /**
     * @brief Runs the main game loop.
     * 
     * This method initializes the game components and manages the game flow,
     * including handling user input, updating game state, and rendering the game.
     */
    void run();
};

#endif // GAME_H