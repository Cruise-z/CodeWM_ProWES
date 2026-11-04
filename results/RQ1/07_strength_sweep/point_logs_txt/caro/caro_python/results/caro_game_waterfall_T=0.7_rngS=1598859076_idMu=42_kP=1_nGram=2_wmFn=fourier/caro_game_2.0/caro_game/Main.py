"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence results in a horizontal win for Player X on the ninth move.
    The board size is 15x15 and Player X starts.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new Caro game with default settings (15x15 board, X starts)
    game = CaroGame()

    # Canonical nine-move sequence resulting in X win
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 7),  # O places at (7,7)
        (7, 5),  # X places at (7,5)
        (7, 8),  # O places at (7,8)
        (7, 4),  # X places at (7,4)
        (7, 9),  # O places at (7,9)
        (7, 3),  # X places at (7,3)
        (7, 10), # O places at (7,10)
        (7, 2),  # X places at (7,2) - This should result in a win for X
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")