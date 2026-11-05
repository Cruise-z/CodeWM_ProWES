"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates form a horizontal line when played by X in order
    moves: List[tuple[int, int]] = [
        (7, 7),  # Move 1: X plays at center
        (7, 6),  # Move 2: O plays adjacent to center
        (7, 8),  # Move 3: X plays adjacent to center
        (7, 5),  # Move 4: O plays adjacent to center
        (7, 9),  # Move 5: X plays adjacent to center
        (7, 4),  # Move 6: O plays adjacent to center
        (7, 10), # Move 7: X plays adjacent to center
        (7, 3),  # Move 8: O plays adjacent to center
        (7, 11)  # Move 9: X plays adjacent to center (winning move)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status of the game
    print(f"Status: {final_game.status().value}")