"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame instance, executes exactly nine moves
to achieve a horizontal win for Player X, prints the final status, and exits.
No loops beyond the fixed sequence, no input, no randomness.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Returns:
        A CaroGame instance with X winning after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence for horizontal win
    # These moves are chosen to create a horizontal line of 5+ stones for X
    # The win occurs on the 9th move
    
    # First five moves by X
    game.move(7, 0)  # X places at (7,0)
    game.move(6, 0)  # O responds  
    game.move(7, 1)  # X places at (7,1)
    game.move(6, 1)  # O responds
    game.move(7, 2)  # X places at (7,2)
    
    # Next two moves by O (blocking)
    game.move(6, 2)  # O places at (6,2) 
    game.move(7, 3)  # X places at (7,3)
    
    # Next two moves by O (blocking)
    game.move(6, 3)  # O places at (6,3)
    game.move(7, 4)  # X places at (7,4) 
    
    # 9th move - X wins with horizontal line
    game.move(7, 5)  # X places at (7,5) creating a line of 6
    
    # Verify the game state after nine moves
    assert game.status() == Player.X
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    return game


if __name__ == "__main__":
    # Execute the demo
    demo_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {demo_game.status().value}")