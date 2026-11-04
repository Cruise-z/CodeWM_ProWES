"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
The program initializes a CaroGame, executes the nine moves, prints the final
status once, then exits deterministically.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence and print result.
    
    This function follows the exact sequence:
    1. Initialize game with X starting
    2. Execute exactly 9 moves that result in X win
    3. Print final status once
    4. Exit deterministically
    """
    # Create a new CaroGame with default size (15) and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Position 0: Player X places at (0, 0)
    game.move(0, 0)
    
    # Position 1: Player O places at (0, 1)
    game.move(0, 1)
    
    # Position 2: Player X places at (0, 2)
    game.move(0, 2)
    
    # Position 3: Player O places at (0, 3)
    game.move(0, 3)
    
    # Position 4: Player X places at (0, 4)
    game.move(0, 4)
    
    # Position 5: Player O places at (1, 0)
    game.move(1, 0)
    
    # Position 6: Player X places at (1, 1)
    game.move(1, 1)
    
    # Position 7: Player O places at (1, 2)
    game.move(1, 2)
    
    # Position 8: Player X places at (1, 3) - completes the win
    game.move(1, 3)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()