"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Position: (7, 0) through (7, 8) - horizontal line
    canonical_moves: List[tuple[int, int]] = [
        (7, 0),  # X move 1
        (6, 0),  # O move 1
        (7, 1),  # X move 2
        (6, 1),  # O move 2
        (7, 2),  # X move 3
        (6, 2),  # O move 3
        (7, 3),  # X move 4
        (6, 3),  # O move 4
        (7, 4),  # X move 5 - completes five in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in canonical_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")
    
    # Verify expected outcome
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9