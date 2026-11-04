"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # These coordinates form a horizontal line: X X X X X _ _ _ _ _ _ _ _ _
    moves = [
        (7, 4),  # X plays at row 7, col 4
        (7, 5),  # O plays at row 7, col 5
        (7, 3),  # X plays at row 7, col 3
        (7, 6),  # O plays at row 7, col 6
        (7, 2),  # X plays at row 7, col 2
        (7, 7),  # O plays at row 7, col 7
        (7, 1),  # X plays at row 7, col 1
        (7, 8),  # O plays at row 7, col 8
        (7, 0),  # X plays at row 7, col 0 - completes 5 in a row, X wins
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")