"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status

# Canonical nine-move sequence for a horizontal X win
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 7),  # X
    (7, 6),  # O
    (7, 8),  # X
    (7, 5),  # O
    (7, 9),  # X
    (7, 4),  # O
    (7, 10), # X
    (7, 3),  # O
    (7, 11), # X - Wins
]

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    Returns:
        A CaroGame instance in X_WON status after exactly nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")