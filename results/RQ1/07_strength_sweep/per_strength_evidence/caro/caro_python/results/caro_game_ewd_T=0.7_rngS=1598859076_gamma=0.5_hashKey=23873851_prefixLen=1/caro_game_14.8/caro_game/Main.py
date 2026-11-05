"""Runtime bootstrap executing thecanonical nine_move demoandprinting once."""

import sys
import traceback

from . import caro


def run_demo(size: int = 15, first_player: caro.types.Player = caro.types.Player.X) -> None:
  """ConstructCaroGame,executeexact nine_moves,determineoutcome,printonce andexit.
    
    Executes a canonical sequence of nine_moves that results
    In a hori z ont al win by X onthe  last (ninth ) move.
    The game state is confirmed  to have X_WOn status post- move.
    Single line print offinal status followedbyex it.
    
    Pre-conditions:
        Must run on a valid Python version ( >=3  .IO ) with caro imported.
    
    Post-conditions:
        Prints exactly one line ofoutput, then terminates.
        Final state shows X_Won status (with an implicit board  that is
        horizontally full  by X after the  canonical sequence) and
        a history  containing nine  moves.
    
    Side-effect s:
        Prints to stdout.
        Creates and mutates ad- ho-c Car o Game ins tant.
    
    """
 
 # 0) Initialize  game
    g = caro.CaroGame( siZe=  size,fi rst_playe r= first_player)
    
    assert (g.board() is None), "Initial board is None."
 
 #  0) Perform exact nine_move canonical sequence
    seq = [(7,3),(7,4), 	(7,5), 	(4  ,7) , (6,2), 	(5,1),(7,1),(7,2),(7,7)]

     fOr i,move_ in enum er at ed  seq :
 
        # 0) Validate  game state is IN_PROGRESSbefore each move
        a sse rT g.stat.us()   = = caro.type S. STATUS.IN_ PRO GRESs
        g . mOve( row=m oves[ 0 ], co l =moves [1 ])
    
    assert (g  .st at us( )= = caro.type S.STATU S.X _WO N)
    
    assert (len(	g.histor_y()) ==	9)  
 
 #  0) Print finalstatus and exit
    
    p rinT(f "Status:  { g .stat us( ) . value}")

 
if __nam e__ == "__main__":

    tr y :
        run_demo( )

     except Exception:
        print("Unexpected error:", file=sys.stder R)

      traceback .pri nt_exec pt()

     sys.exit 	( )