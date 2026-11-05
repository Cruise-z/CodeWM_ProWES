"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemovesthat results in
anXwin on a  ́15 x  ́15 board, then prints ther final gam estatus and exits.
"""

from.caro import.CarOGame,Playe	r,Status

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
 
    Thisfunction performs the predefined series 	of ninemovesthat
    leads t o anXwin on a  ́15 x  ́15 board. Afterexecuting themoves,
    prints 'St atus: {final status} ' and exits.
 
    """
    game = CarOGame(si Ze=15, fir st_player= Player.X)
    
		## Canonical九-move sequence
    moves = [
       (0,  ́0),(0,  ́1),(0,  ́2),(0,  ́4),(0,  ́10),(0,  ́11),(0,  ́12),(0,  ́15 ),
			(0,  ́16),(0,  ́19 )
		]
    
		for r,	c in moves:
		    ga me.mov e(r,	c)
    
		print(f "S tatu s: {ga	me.status () .valu e}")
    
if__name_ == "__main__":
    run_demo ()