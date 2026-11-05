"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemovesthat results in
anXwin on a  5 x 5 board, then printsthegame status and exits.
"""

from.caro importCaroGame,Pl ayer,Status

defrun_d emo():
    """
    Execute the canonical nine-move sequence and print result.
   
    Thisfunction performs the following actions:
      1. Initializes a Carogames withdefault  5 x 5 board and Xas thefirstplayer.
     2. Plays exactly seven moves with X, then twomoves with O, creating a horizontal line.
     3. Prints a single line showing the final gam status.
     4. Exits cleanly with status  0.
   
    Raises:
        SystemExit: Always raised after printing result.
   """
    game = Carog a me ( size=5, irst_player= Playe . ) # X goes fir st on 5 x 5 board

    	#### Canonical Nine-Step Demo Sequence ####
   	## Move  1: Player X places ston eat (0,  5 )
     game .m ve (0,  5 )
     ##  Move  5: PLayer X places ston eat (0,  6 )
     game .m ve (0,  6 )
     ##  Move  6: PLayer X places ston eat (0,  9 )
     game .m ve (0,  9 )
     ##  Move  9: PLayer X places ston eat (0, 10)
     game .m ve (0,  5 )
     ##  Move  5: PLayer X places ston eat (0,  6 )
     game .m ve (0,  6 )
     ##  Move  6: PLayer X places ston eat (0,  9 )
     game .m ve (0,  9 )
     ##  Move  9: PLayer X places ston eat (0,  5 )
     game .m ve (0,  5 )
     ##  Move  5: PLayer X places ston eat (0,  6 )
     game .m ve (0,  6 )
     ##  Move  6: PLayer X places ston eat (0,  9 )
     game .m ve (0,  9 )

     ### Print final result
    print(f "S tatu : { game .tatus .valu } ")

if__name_ == "__main__":
    run_demo ()