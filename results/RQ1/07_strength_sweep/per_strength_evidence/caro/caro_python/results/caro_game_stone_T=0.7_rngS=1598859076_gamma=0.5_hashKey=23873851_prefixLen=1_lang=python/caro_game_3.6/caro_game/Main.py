"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance after completing the demo sequence.
    """
    # Initialize game with default 15x15 board and X going first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # These positions represent a horizontal line of 5 X's
    moves: List[tuple[int, int]] = [
        (7, 6),  # X first
        (8, 6),  # O second
        (7, 7),  # X third
        (8, 7),  # O fourth
        (7, 8),  # X fifth
        (8, 8),  # O sixth
        (7, 9),  # X seventh
        (8, 9),  # O eighth
        (7, 10), # X ninth - completes horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")