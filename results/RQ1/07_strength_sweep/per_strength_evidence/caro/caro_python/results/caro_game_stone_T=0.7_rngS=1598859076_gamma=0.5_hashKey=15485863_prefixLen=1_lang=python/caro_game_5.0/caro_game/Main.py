"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status

# Canonical九步走棋序列（水平X获胜）
_CANONICAL_MOVES: Final[tuple[tuple[int, int], ...]] = (
    (7, 7), (7, 6), (7, 8), (7, 5), (7, 9),
    (7, 4), (7, 10), (7, 3), (7, 11)
)

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    Returns:
        CaroGame: The game state after exactly nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")