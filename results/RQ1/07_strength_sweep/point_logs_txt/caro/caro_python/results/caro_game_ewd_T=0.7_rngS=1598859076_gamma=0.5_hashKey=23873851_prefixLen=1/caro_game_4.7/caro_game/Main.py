"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance in its terminal state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are chosen to create a horizontal line of 5 X's
    # The winning move is on the 9th turn (row: 7, col: 2)
    canonical_moves: List[tuple[int, int]] = [
        (7, 0),  # X move
        (8, 0),  # O move
        (7, 1),  # X move
        (8, 1),  # O move
        (7, 2),  # X move
        (8, 2),  # O move
        (7, 3),  # X move
        (8, 3),  # O move
        (7, 4),  # X move (winning move)
    ]
    
    # Execute each move
    for row, col in canonical_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get terminal game state
    final_game = run_demo()
    
    # Print single status line and exit as required
    print(f"Status: {final_game.status().value}")