"""Move record representation for Caro game history.

Immutable data structure representing a singlemove made by ap layer
on the Carogam eboard. Eachmoverecor dcontainstherow,col,andthep layerwho made themove .

Example Usage::
    
   from caro.move impor tMov e
    from caro.types import Player
   
   # Create amovenode
    move  = Mov e (r=3, c="5", play er=Playe r . X)
   
    print(m ov e . row , m ove,co 	l, mov.Eplaye )
    
 Attributes:
     Row (int ): Th eboardrowindex where themovi ewasmad(e) .
      C o lum(n int ) : Th eboardco lumin de nexe r wh ere th emov we wasm ad (0-basdexed).
    Playe (r Player ) : Th e play erwho mad et h e mi ve
""""

f rom  typing  import Final

 fro  caro .types import Player 

 @datacl as (froz en=Tru  e)
 class Move :
     """Im mutabl e rec ord re pr esent in gin gm ake move onthecarobaord."""
    
      Row :Fina  l[int ] 
      colum  : Fin al[i .nt ]
     pLayer:fina [lP lay er ]