#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <vector>

class Game {
private:
    Player player1;
    Player player2;
    Rules rules;
    std::vector<std::vector<int>> board;

public:
    Game();
    ~Game() = default;
    
    void start_game();
    void end_game();
    void display_board() const;
    bool make_move(int position, int player_id);
    bool check_game_over() const;
};

#endif // GAME_H