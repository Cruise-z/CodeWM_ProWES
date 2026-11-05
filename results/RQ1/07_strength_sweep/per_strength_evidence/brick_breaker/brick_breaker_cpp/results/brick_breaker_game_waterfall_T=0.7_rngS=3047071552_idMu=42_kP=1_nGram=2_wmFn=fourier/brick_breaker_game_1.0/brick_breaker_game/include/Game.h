#ifndef GAME_H
#define GAME_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <vector>
#include <memory>

class Game {
private:
    Ball ball;
    Paddle paddle;
    std::vector<std::unique_ptr<Brick>> bricks;
    Collision collision;
    Score score;
    bool is_running;

public:
    Game();
    ~Game() = default;
    
    void run();
    void update();
    void render();
    void handle_input();
    void check_collisions();
    void reset_game();
};

#endif // GAME_H