"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Moves 1-8: X places stones horizontally
    moves_x = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    
    # Move 9: O blocks the potential win
    moves_o = [(6, 3), (6, 4), (6, 5), (6, 6), (6, 7), (6, 8), (6, 9), (6, 10)]
    
    # X makes the winning move on the 9th turn
    winning_move = (7, 11)
    
    # Execute move sequence
    for row, col in moves_x:
        game.move(row, col)
        
    for row, col in moves_o:
        game.move(row, col)
        
    # Make the winning move for X
    game.move(*winning_move)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")