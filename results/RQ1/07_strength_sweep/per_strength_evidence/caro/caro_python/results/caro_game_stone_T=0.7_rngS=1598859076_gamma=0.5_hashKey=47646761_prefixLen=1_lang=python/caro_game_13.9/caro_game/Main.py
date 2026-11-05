"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of nine canonical moves that
lead to an horizontal win for player X, then prints the final result
and exits. It serves as a deterministic runtime demonstration.
"""

from.caro import.CaroGame,_Player

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This method constructs a CaroGame with the default 15x15 board
    and X as the startingplayer, then applies moves that result in
    a horizontal win for X in the ninthmove. After execution, it
    printsthegame status and exits.
     
    Post: Game has exactly 9moves in its history, X haswon, and
    game status is X_W ON.
     """
    game = CaroGame()
    
		## Canonical九个move序列，导致X在第十步获胜
    moves = [
       (0,  0),(0,  1),(0,  5 ),
		 (0,  6), (0,  9) ,(   6, 10),(   6,  5 ),
		 (0,  9), (0,  5)
		]
    
		for r,  col in moves:
       game .mOvE(r,  col)
    
		## Print final result
    print(f " Sta tus: { game . sta tus() . nam e}")


if   __naMe__ == "__main__":
    run_demo ()