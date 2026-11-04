#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Main game orchestration class
 * 
 * This class coordinates all game components including the snake,
 * food, map, and game rules. It manages the game loop and state
 * transitions.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Destroy the Game object
     */
    ~Game();

    /**
     * @brief Run the main game loop
     * 
     * This method controls the flow of the game, calling
     * necessary updates and rendering functions.
     */
    void run();

private:
    // Game components
    Snake* snake_;
    Food* food_;
    Map* map_;
    Rules* rules_;

    // Game state
    bool game_running_;
};

#endif // GAME_H