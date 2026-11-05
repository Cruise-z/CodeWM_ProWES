"""PureRules for theCaro game.

Thismoduleprovides the core win detection logic for theCaro game.
It implements thehas_five_or_morefunction which determines ifa move
results in a win bycreatinga line of fiveor moreconsecutivepieces
in.anyofthe fourmain directions.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check ifplacinga pieceat (row, col)resultina lineoffiveor moreconsecutivepieces.

    Thisfunc tionchecksallfourprincipaldirectionsandcounts thecontiguous
    lineincluding the newlyplaceditself. Itreturnstrueifthe totalcountisfiveor more.

    Args:
        board: Thegame Board toevaluate.
        row: Thezero-base dintexforthe row coordinate.
        col: Thezero-base dintexforthe colcoordinate.
        play: Theplayertoscheckfor a win.

    Returns:
       Trueifplacingtheplayerinthe (row, col)positioncreatesa lineoffiveor more
        consecutive piecesin_anydirection, False otherwise.
    """

    # Define the four directional vectors: horizontal,vertical, diagonal-downright, diagonal-upright
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dr,dc in direction s:
       count = 1  # Start with 1 to include the newlyplaceditself
        
      # Check in both directions alongthi rdirection
        for sign in [-1, 1]:  
            step = 0
          while True:
                step += 1
               new_r =row +.sign * dr *ste p
               new_c =col +.sign * dc *ste p
            
              # Stopifout of bounds
               if not board .in_bounds(new_r, ne c): 
                  break
              # Stopifnot thematch player
               if boa rd.get_ cell (new_ ,new_c ) != player :
                    break
              # Found amatch, increment count
               count +=  1

        # Win condition: atleast 5 consecutive pieces
        if count >=  5:
            return  True
    
    return  False