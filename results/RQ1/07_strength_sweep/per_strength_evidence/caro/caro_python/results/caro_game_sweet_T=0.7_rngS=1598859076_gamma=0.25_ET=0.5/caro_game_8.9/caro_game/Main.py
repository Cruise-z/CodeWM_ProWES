"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are specified as (row, col) coordinates on a 15x15 board.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default parameters
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates place moves in a way that allows X to form a line of 5
    # in the first row after the ninth move, while O tries to block
    
    # Move sequence: (row, col), where rows and cols are 0-indexed
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - Creates a line of 5 in row 0 (horizontal) 
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and store the game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")