"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This simulates a deterministic, canonical gameplay demonstration.
    
    Returns:
        The final CaroGame instance after all moves have been executed.
    """
    # Create a new game with default parameters (15x15 board, X starts)
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # This creates a horizontal line of X pieces that results in a win on the 9th move
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10), # X places at (7, 10) - this completes a horizontal line of 5 X pieces and wins the game
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status of the game as a single line
    print(f"Status: {final_game.status().name}")
    
    # Exit cleanly
    exit(0)