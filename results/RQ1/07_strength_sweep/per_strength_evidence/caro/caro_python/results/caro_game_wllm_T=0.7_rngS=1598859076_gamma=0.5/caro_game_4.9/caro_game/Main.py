"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame, executes the exact nine-move sequence
to produce a horizontal win for Player X, prints the final status, and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration and return the final game state.
    
    The sequence places X stones at positions (7,0) through (7,8) forming
    a horizontal line that wins on the ninth move. O makes no moves.
    
    Returns:
        The game state after nine moves, which should have X_WON status.
    """
    # Construct game with default 15x15 board, X starting first
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence:
    # X places stones horizontally at rows 7, columns 0-8
    # O makes no moves, allowing X to win
    moves = [(7, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final state matches expectations
    assert game.status() == Player.X
    assert game.current_player() == Player.X
    assert len(game.history()) == 9
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")