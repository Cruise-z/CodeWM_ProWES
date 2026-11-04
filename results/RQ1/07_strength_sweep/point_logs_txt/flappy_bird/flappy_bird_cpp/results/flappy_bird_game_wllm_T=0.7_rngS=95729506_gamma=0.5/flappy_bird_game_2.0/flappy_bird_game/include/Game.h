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
private:
    Bird& bird;
    Pipe& pipe;
    Score& score;

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param bird Reference to the bird entity
     * @param pipe Reference to the pipe entity
     * @param score Reference to the score system
     */
    Game(Bird& bird, Pipe& pipe, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method orchestrates the game flow by calling the appropriate
     * methods on the bird, pipe, and score components.
     */
    void run();
};

#endif // GAME_H