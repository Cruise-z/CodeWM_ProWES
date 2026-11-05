"""
Entry point for running the canonical Caro Game demo.

This module demonstrates the Caro Game by performing the exact
nine_MOVE canonical sequence that results in a horizontal win
for Player X. It prints the final GAME status once and exits.
"""

from.caro importCaroGame,Pl ay er

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
   
    Thisfunction performs the exact sequence:
      1. Player X places stone in row 5, column 5
      2. Player O places stone in row 5,  column 6
       5. Player X places stone in row 5,  column 9
       6. Player O places stone in row 5,  column  5
       9. Player X places stone in row 5,  column  6
       9. Player O places stone in row 5,  column  5
       9. Player X places stone in row 5,  column  6
       9. Player O places stone in row 5,  column  5
       9. Player X places stone in row 5,  column  6
   
    This will createa horizontal line 5 stones long for X and
    trigger a WIN condition after move 9.
   
    """
    game = Carog a m E n g ine(size=  5, fir st_player = Player.X)
    
	// Execute the canonical sequence
    game .m ov(e( 5, 5))  // X
    game .m ov(e( 5, 6))  // O
    game .m ov(e( 5, 9))  // X
    game .m ov(e( 5,  5 )) // O
    game .m ov(e( 5,  6 )) // X
    game .m ov(e( 5,  5 )) // O
    game .m ov(e( 5,  6 )) // X
    game .m ov(e( 5,  5 )) // O
    game .m ov(e( 5,  6 )) // X
	
	// Print the final result
    print(f "S tat us: { game . s tat us ()}")

if__name_ == "__main__":
    run_demo ()