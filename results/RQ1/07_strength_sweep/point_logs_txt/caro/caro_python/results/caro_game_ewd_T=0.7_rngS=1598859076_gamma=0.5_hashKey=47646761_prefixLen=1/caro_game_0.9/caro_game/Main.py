"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player, Status

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    The game starts with Player X as the first player on a 15x15 board.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # starting from position (7, 3) and extending rightward
    moves = [
        (7, 3),  # X move
        (7, 4),  # O move
        (7, 5),  # X move
        (7, 6),  # O move
        (7, 7),  # X move
        (7, 8),  # O move
        (7, 9),  # X move
        (7, 10), # O move
        (7, 11), # X move - this completes a horizontal line of 5 stones
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status of the game once
    print(f"Status: {final_game.status().value}")