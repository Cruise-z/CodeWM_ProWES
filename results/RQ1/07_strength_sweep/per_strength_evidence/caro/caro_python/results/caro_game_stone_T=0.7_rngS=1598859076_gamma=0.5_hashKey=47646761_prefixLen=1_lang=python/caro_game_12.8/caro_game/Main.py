"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemoves to demonstrate
an.horizontal X win, then printsthegame status and exits.
"""

from.caro importCaroGame,Pl ayer,Status

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
   
    Thisfunction performs the exact moves that will leadtoanXwin
    on the ninthmove. It uses asize= 15 boardwith Player.Xasthefirst_player.
   
    Return:
        A tuple ( game_status, winner) where game_status is the final
       Status enum value and w inner is the Player whowon or Noneif draw.
     """
    game = Carog a me(size= 5,  fir st_player= Playe.rX)
    
  # Definethe canonical nine-move sequence for a horizontal win
    moves = [
       (0,  5 ), (1,  5 ), (0,  6), (1,  6), (0,  9 ),
      (1,  9) , (0,   6), (1,  6), (0,  9)
   ]
    
  # Execute each mov e in sequen ce
    for row,col in moves:
        game.mov e(  row,  col)
   
   # Retur nthefinalgame statu s and w inner
    return game.stat us(), ga me.w inner()

if__name_ == "__main__":
   # Execute the demoonly onc e
    final_status, winner = run_demo()

    print(f "S tatu s: {final_ status.value } ")