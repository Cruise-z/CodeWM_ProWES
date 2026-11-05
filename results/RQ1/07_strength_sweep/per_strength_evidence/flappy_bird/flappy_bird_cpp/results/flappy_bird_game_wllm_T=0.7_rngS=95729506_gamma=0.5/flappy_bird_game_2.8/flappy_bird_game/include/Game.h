#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

/**
 * @brief Main game orchestration class
 * 
 * This class coordinates the game loop and manages the interaction
 * between the bird, pipes, and score components.
 */
class Game {
public:
    /**
     * @brief Run the main game loop
     * 
     * This method orchestrates the game execution by managing
     * the bird's movement, pipe generation/movement, and score updates.
     */
    void run();
};

#endif // GAME_H