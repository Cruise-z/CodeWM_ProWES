"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Moves 1-8: Player X places stones horizontally
    moves = [
        (7, 6),  # X at center left
        (7, 7),  # X at center
        (7, 8),  # X at center right
        (7, 9),  # X at center right+1
        (7, 5),  # X at center left-1
        (6, 6),  # O at top-left
        (6, 7),  # O at top-center
        (6, 8),  # O at top-right
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Ninth move: Player X wins horizontally
    game.move(7, 10)  # X at center right+2 to complete five in a row
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")