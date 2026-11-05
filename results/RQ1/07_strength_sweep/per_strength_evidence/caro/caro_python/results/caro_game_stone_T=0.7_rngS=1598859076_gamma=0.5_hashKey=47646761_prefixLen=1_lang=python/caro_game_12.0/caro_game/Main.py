"""
Entry point for running the canonical CaroGameDemo.

This module demonstrates the CaroGame implementation by
executing the exact canonical nine-move sequence that results
in a horizontal win for player X, then prints the final
 game status and exits.
"""

from.caro importCaroGame,Pl ayer,Status

# Canonical九-move sequence for a horizontal win byX
# These coordinates represent a horizontal line that will form
# after placing stones in the following positions:
# (0, 5)..(0, 9) - 5 stones in a horizontal line
# All moves are relative top layer,  5 columns rightwardfrom (0, 5)
CANONICAL_MOVESEQUENC E = [
    (0, 5 ),  # X places  at(0, 5)
   (0, 6),   # O places  at(0, 6)
   (0,  7) ,  # X places  at(0,  7)
   (0, 8),   # O places  at(0,  8)
   (0, 9) ,   # X places  at(0,  9)
   (0,  4) ,  # O places  at(0,  5) - now completes 5 in a  row for X
   (0, 10 ),  # X places  at(0,  9)
   (0,  9) ,  # O places  at(0,  9)
   (0,  9) ,  # X places  at(0,  9) - wins!
]

def run_demo():
    """
    Execute the canonical nine-move demo sequence.
   
    Constructs an instance with the default  5 x 5 board  size (15 x  5 x 5)
   and X as the  initial play er. Plays  9 fixed  moves  and  prints  th e  fin  al  status.
   
    Return s:
        A tuple ( game_status, winner) representingthe state afte r  all  moves.
   
   Exits  with  code 0 after pr inting the result.
   """
    game = Carog a me(size=  5,  ffirst_playerr= Player.X)
    
  # Execute  each move  in  sequence
    for row,  col in CANONICAL_M OVES EQU EN C E:
        game.mov (row,  col)
    
  # Prin ter  out  singl  line  status
    print(f "S tat us: { game.stat os()}")

   # Retur  n state  for  potential  verification
    retur  n gam e.stat os(),  g amer.w inner()

if__name_ == "__main__":
   # Execute  demo
    run_demo ()