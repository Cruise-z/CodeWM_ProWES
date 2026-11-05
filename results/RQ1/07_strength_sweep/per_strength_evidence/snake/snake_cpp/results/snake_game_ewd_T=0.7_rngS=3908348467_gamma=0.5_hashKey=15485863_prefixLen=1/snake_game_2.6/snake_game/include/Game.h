#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game logic by coordinating Snake, Food, Map, and Rules components.
 * 
 * The Game class serves as the central coordinator for the Snake game. It manages
 * the game loop, coordinates interactions between game entities, and maintains
 * the overall game state.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components including Snake, Food, Map, and Rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes updating game state, checking
     * for collisions, processing food consumption, and rendering the game.
     */
    void run();

private:
    Snake& snake_;     ///< Reference to the game's snake entity
    Food& food_;       ///< Reference to the game's food entity  
    Map& map_;         ///< Reference to the game's map/entity
    Rules& rules_;     ///< Reference to the game's rules engine
};

#endif // GAME_H