#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Game orchestrator that coordinates all game components
 * 
 * The Game class manages the overall game lifecycle by coordinating
 * the Snake, Food, Map, and Rules components. It handles the main game loop
 * and state transitions.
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
     * This method executes the game lifecycle including initialization,
     * game updates, and rendering until the game ends.
     */
    void run();

private:
    // Game components
    Snake* snake_;
    Food* food_;
    Map* map_;
    Rules* rules_;

    // Game state
    bool is_running_;
};

#endif // GAME_H