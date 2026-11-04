"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates assume a 15x15 board with 0-indexed rows and columns
    moves: List[tuple[int, int]] = [
        (7, 0),  # X plays first
        (8, 0),  # O responds
        (7, 1),  # X plays
        (8, 1),  # O responds
        (7, 2),  # X plays
        (8, 2),  # O responds
        (7, 3),  # X plays
        (8, 3),  # O responds
        (7, 4),  # X plays - this should result in X winning
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")