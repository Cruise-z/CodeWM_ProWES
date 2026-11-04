#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

class Game {
public:
    Game();
    ~Game();
    
    void run();
    
private:
    Bird* bird_;
    Pipe* pipe_;
    Score* score_;
};

#endif // GAME_H