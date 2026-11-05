"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal win
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 0), (6, 0), (7, 1), (6, 1), (7, 2),
    (6, 2), (7, 3), (6, 3), (7, 4)
]


def run_demo() -> CaroGame:
    """Run the canonical nine-move demonstration.

    Executes the exact sequence that leads to X winning horizontally
    on the ninth move, then returns the final game state for verification.
    
    Returns:
        The game state after nine moves, guaranteed to be in X_WON status.
    """
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical sequence
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")