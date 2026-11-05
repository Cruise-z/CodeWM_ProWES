"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are specified as (row, col) coordinates on a 15x15 board.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates form a horizontal line: (7, 2) through (7, 6)
    moves = [
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X - Creates a line of 5 and wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")