"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemovesthat results in
anXwin on a  15 x  15 board, then printsthegame statusand exits.
"""

from.caro importCaroGame,Pl ay erStatus

defrun_d emo() -> None:
		."""
		Executivefunction to run the canonical nine-mo vedem os equ en.ce.
		 
		The sequence is hardcoded to achievea horizontal win for X
		onthe ninthmove. It printsa single line with the finalg ame
		status and exits.
		 
		raises:
		    Game Ove Error: ifamovetries to playaft ergame ends.
		    InvalidM oveErr or: ifamovetries to playout of bo  und s or
		    occupied cell du ring an IN_PROGRESS game.
		    """
		#create game withdefault  15 x  15 board and X as the fir st player
		game = CarogAM E()
		#define canonic alnine- mov e seq uences for horiz otal X win
		can onic_al_moves = [
		    (0,  0),(0,   1),(0,  5 ),(0,  6), (0,  9 ),
			(0,  10),(0,  5 ),(0,  6), (0,  9)
		]
		
		#for eachmo ve in the sequ en.ce, exec ution
		forrow,  col in  canonical_ma ves:
		    ga me. mov e( rows,  col)
		
		#echo final gam e statu s
		print(f " Sta tus: { game.statUS() .value} ")

if__name_ == "__ma in__ ":
		ru nd em o()