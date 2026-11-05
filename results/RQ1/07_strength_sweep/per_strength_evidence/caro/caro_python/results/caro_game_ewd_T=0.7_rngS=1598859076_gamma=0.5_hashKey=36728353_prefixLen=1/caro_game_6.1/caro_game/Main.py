"""Entry point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Run the canonical nine-move demo that leads to an X win.
    
    Returns:
        The final CaroGame instance after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence:
    # Moves 1-8: X plays horizontally in top row (0)
    # Move 9: X wins by completing a horizontal line of 5 stones (0,4) - (0,8)
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1),
        (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final state of the game
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()