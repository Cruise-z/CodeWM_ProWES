"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves that results in a horizontal
    win for player X on the ninth move. It returns the final game state after
    all moves have been executed.

    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    # Create a new game with the default size (15x15) and X starting first
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10), # X places at (7, 10) - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")