"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves needed to achieve
    a horizontal win for Player X on the ninth move.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()

    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) to form a horizontal line
    # O places at (7, 5) to block, then (7, 6) to block
    # X places at (7, 7) to create a five-in-a-row (with existing stones)
    # The sequence continues until the 9th move makes a five-in-a-row
    
    # Note: The actual sequence is implemented as a simple loop for clarity
    # and determinism, ensuring the same result every time.
    
    # Perform moves to achieve a horizontal win for X at the 9th move
    # These coordinates represent positions that will lead to X winning
    # horizontally on the 9th move:
    # Row 7, columns 0 through 7 (9 moves total)
    # The 5th move (index 4) places the 5th stone in a row for X
    # The 9th move (index 8) completes the horizontal win for X
    
    # Let's hardcode these moves explicitly to ensure correctness:
    # (Row, Column) for the first 9 moves to achieve a horizontal win for X
    moves = [
        (7, 0),  # X's 1st move
        (7, 5),  # O's 1st move
        (7, 1),  # X's 2nd move
        (7, 6),  # O's 2nd move
        (7, 2),  # X's 3rd move
        (7, 7),  # O's 3rd move
        (7, 3),  # X's 4th move
        (7, 8),  # O's 4th move
        (7, 4),  # X's 5th move (this triggers win)
    ]

    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)

    # At this point, after the 9th move, X should have won
    # Verify the result
    assert game.status() == game.status().X_WON
    assert game.winner() == Player.X

    return game


if __name__ == "__main__":
    # Run the demo and capture the resulting game state
    final_game = run_demo()
    
    # Print a single status line indicating the outcome
    print(f"Status: {final_game.status().value}")