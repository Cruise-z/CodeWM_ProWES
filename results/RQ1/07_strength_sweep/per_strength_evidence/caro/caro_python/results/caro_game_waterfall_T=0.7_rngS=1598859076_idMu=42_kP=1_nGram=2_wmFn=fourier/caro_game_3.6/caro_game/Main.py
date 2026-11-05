"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status

# Canonical nine-move sequence to achieve a horizontal X win
_CANONICAL_MOVES: Final[tuple[tuple[int, int], ...]] = (
    (7, 6),  # X first
    (7, 5),  # O second
    (7, 7),  # X third
    (7, 4),  # O fourth
    (7, 8),  # X fifth
    (7, 3),  # O sixth
    (7, 9),  # X seventh
    (7, 2),  # O eighth
    (7, 10),  # X ninth - win condition
)


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.

    Returns:
        The CaroGame instance after executing the sequence, which should have
        Status.X_WON.
    """
    # Create a new Caro game with default size (15) and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute each move in sequence
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Print the status as requested
    print(f"Status: {final_game.status().value}")