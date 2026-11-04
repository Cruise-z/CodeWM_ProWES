"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence produces a horizontal win for Player X on the ninth move.
    This function performs exactly the nine moves described in the design,
    then returns the game object in its final state.
    
    Returns:
        A CaroGame instance in its final state after the canonical sequence.
    """
    # Initialize the game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These coordinates represent a horizontal line for X to win
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10)  # X places at (7, 10) - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")