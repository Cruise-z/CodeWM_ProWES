#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

class Game {
private:
    Player* player1;
    Player* player2;
    Rules* rules;

public:
    Game();
    ~Game();
    
    void start_game();
    void end_game();
};

#endif // TICTACTOE_GAME_H