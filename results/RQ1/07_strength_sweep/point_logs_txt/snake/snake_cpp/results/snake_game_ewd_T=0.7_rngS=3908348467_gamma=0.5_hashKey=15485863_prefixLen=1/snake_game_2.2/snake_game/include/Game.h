#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Main game orchestrator class
 * 
 * This class coordinates all game components including the snake,
 * food, game map, and game rules. It manages the game loop and
 * overall game state.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * This method executes the primary game loop which handles
     * updating game state, processing input, and rendering the game.
     */
    void run();

private:
    // Game components
    Snake& snake_;
    Food& food_;
    Map& map_;
    Rules& rules_;

    // Game state management
    bool is_running_;
};

#endif // GAME_H