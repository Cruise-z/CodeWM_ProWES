"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are specified as (row, col) coordinates on a 15x15 board.
    
    Returns:
        The CaroGame instance in its final state afternine moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates form a horizontal line of 5 stones for X
    moves = [
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
        (7, 7),  # X
        (8, 7),  # O
        (7, 8),  # X
        (8, 8),  # O
        (7, 9),  # X - winning move
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")