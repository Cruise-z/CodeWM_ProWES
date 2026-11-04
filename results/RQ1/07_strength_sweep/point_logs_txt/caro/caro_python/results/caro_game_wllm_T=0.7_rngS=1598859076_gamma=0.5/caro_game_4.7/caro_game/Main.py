"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame instance, executes the exact nine-move
sequence that results in a horizontal win for Player X, prints the final
status, and exits. It serves as a deterministic demonstration of the game
engine's behavior without any I/O interactions beyond a single print statement.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is hardcoded to produce a horizontal win for Player X
    on the ninth move. This function is intended for runtime testing
    and demonstration purposes only.
    
    Returns:
        A CaroGame instance in the final state (X_WON).
    """
    # Construct game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence:
    # Moves 1-8: Player X places stones horizontally
    # Move 9: Player X places last stone to form five-in-a-row, win
    moves = [
        (7, 6),  # X plays at center-left
        (7, 7),  # O plays adjacent to X
        (7, 5),  # X plays leftward
        (7, 8),  # O plays adjacent to X
        (7, 4),  # X plays leftward
        (7, 9),  # O plays adjacent to X
        (7, 3),  # X plays leftward
        (7, 10), # O plays adjacent to X
        (7, 2)   # X plays leftward - wins with five-in-a-row (horizontal)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # The game should now be in X_WON status
    return game


if __name__ == "__main__":
    # Execute the demo sequence and retrieve final state
    final_game = run_demo()
    
    # Print the final status as required by protocol
    print(f"Status: {final_game.status().value}")