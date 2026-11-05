"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are specified as (row, col) coordinate pairs on a 15x15 board.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates form a horizontal line when played by X
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Creates a line of 5 in a horizontal direction from (7,1) to (7,5)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final state for potential testing
    return game

if __name__ == "__main__":
    # Run the demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")