#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
private:
    std::vector<int> marks;

public:
    Player() = default;
    ~Player() = default;
    
    void place_mark(int position);
    const std::vector<int>& get_marks() const;
};

#endif // PLAYER_H