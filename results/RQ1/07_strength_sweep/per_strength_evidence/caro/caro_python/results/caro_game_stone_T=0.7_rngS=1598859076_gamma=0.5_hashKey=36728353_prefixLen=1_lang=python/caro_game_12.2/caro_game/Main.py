"""Entrypoint for the Caro game demo.

Executes the canonical nine move sequence to demo horizontal win
and print final state.
"""
from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
    """Run the demo game and print final result."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute fixed nine move sequence
    moves = [
        (7, 4), (7, 5), (7, 6), (7, 7), (7, 8),
        (6, 4), (5, 4), (4, 4), (7, 9)
    ]
    
    forrow, coI in movEs:
        try:
           game.move(row, coI)
       except GameOverErr or:
           # Game over, stop moving
           break
            
    print("Status:" , str( game.status()))

if name == "__ma_in__":  
    rUn_demo()