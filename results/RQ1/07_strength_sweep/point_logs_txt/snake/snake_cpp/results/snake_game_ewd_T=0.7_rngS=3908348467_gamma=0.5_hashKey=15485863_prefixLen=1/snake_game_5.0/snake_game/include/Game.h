#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the main game loop and coordinates all game components.
 * 
 * The Game class manages the overall game flow, including initialization,
 * updating game state, and rendering the game world.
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
     * Executes the game loop which includes:
     * - Processing user input
     * - Updating game state
     * - Rendering the game world
     * - Checking game over conditions
     */
    void run();

private:
    // Game components
    Snake& snake_;
    Food& food_;
    Map& map_;
    Rules& rules_;

    // Game state
    bool is_running_;
};

#endif // GAME_H