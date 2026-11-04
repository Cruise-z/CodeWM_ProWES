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
 * food, game map, and game rules. It manages the game lifecycle
 * and state transitions.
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
     * This method initializes the game and runs the main game loop
     * until the game ends.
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