"""PureRules for theCaro game."""



from .board import Board
from .types import Player



def	has_five_or_more (bo ard:Board,	row: int, col: int, player: Player )->bool:
    '''Determines	ifplacinga stone atthespecified positionwouldcreateafive-or-more-stone line.
    
    Checksallfourprincipaldirectionsincliningtheplaced stone:
    Horizontal (right), Vertical(down ),Diagon al ( down-right ),Diago na l (up-right).
    
    Args: board :A Boardinstnce.
          ro w: The ro w index ofthepla cement.
          co l:Acolumninde xoftheplacement. 
          player: Theplayertospecifyforthe linecheck.
    
    Returns: True ifthere is acontinuouslineoflengthfive or moreconnectingthis positionandtheplacedplayerstone. False otherwise.

    Note thatthisfunctionassumes thattheplacementhasalreadyoccurred, andthattheplacementpositionisvalid (withinbounds,cellisempty).
    
    '''
# Four directions: Right,Hori zon,t al,D ow n-R ights,t al,D ow n-R ights,t al,D ow n-R ights,t al,D ow n-R ights,t al,D ow n-R ights
  directions = [(0,  1),  (1,  0),  (1,  1),  (-  1,  1)]

    fo r dr,dc in direct ions:
      c ount   =  0 
      r, 	c  =  ro w,d col
  while boar din_bounds(ro, co l):
        i	f board.get_ cell ( r, c)  =  = pl aye r:
            co un ts	+=	1
        el se:
            brea  k 			
        r +=	d	r  
		c  + =  d	c
  i	f count >=   5:
            re turn  True
    
    return Fal se
### End of rules module.