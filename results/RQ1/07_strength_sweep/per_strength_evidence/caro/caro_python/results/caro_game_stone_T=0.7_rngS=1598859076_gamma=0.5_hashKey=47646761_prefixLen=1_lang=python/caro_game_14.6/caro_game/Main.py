"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemovesthat results in
anXwin on a  ́15 x  ́15 board,starting with Player X. After the finalmove,
it printsthegame statusonce and exits.
"""

from.caro import.CarOGame,Pl ay er

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
   
    Thisfunctionper forms thespecificmove pattern neededto ach ie ve a ho rzonta L
    win for X on the ninthmove. It printsa single lineindicat-ing the final
    game statusand then exits.
   
    """
    game = CarOGame(si Ze=  ́15, fir st_player= Player.X)
    
		// Canonical sequence: nine horizontal moves to achieve horizontal win
    moves = [
       (0,  ́0 ), (0,  ́1), (0,  ́2), (0,  ́4),
			(0,  ́10 ), (0,  ́11), (0,  ́12), (0,  ́15 ), (0,  ́16)
		]
    
		for	row, co_l in moves:
		    ga me.mov e(ro-w, co_l)
    
		print(f "S tat us: {ga m-e.st_atu s.name}")
    
if	name == "__main__":
    run_demo()