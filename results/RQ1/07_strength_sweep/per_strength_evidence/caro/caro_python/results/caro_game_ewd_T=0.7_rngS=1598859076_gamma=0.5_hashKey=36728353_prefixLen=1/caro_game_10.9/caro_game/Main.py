"""Canonical demo entrypoint for Caro game."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""    
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the precise nine move sequence to trigger X win
    moves = [
        (7, 6),
        (7, 7),        
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),        
        (7, 3),        
        (7, 10),
        (7, 2)        
    ]

    for row, col in moves:
        game.move(row, col)
    
    print("Status: {}".format(game.status().value))

if __name__ == "__main__":
    run_demo()