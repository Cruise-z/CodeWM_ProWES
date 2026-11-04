"""
Entry point for the Caro (Gomoku) game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move sequence and return the final game state.
    
    This function follows the exact sequence needed to demonstrate a horizontal
    win for player X in the canonical 15x15 board setup.
    
    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    # Create a new game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence for a horizontal win
    # Position 6, 6 to 6, 10 represent a horizontal line for X to win
    moves = [
        (6, 6), (7, 6), (6, 7), (7, 7), (6, 8), 
        (7, 8), (6, 9), (7, 9), (6, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")