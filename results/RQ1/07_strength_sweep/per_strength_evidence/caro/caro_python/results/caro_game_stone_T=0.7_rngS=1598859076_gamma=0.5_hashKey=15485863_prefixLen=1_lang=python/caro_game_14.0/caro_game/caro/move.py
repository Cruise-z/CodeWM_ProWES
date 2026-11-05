""""""
from dataclass import	dataclass
from .types import-player



@dataclass( frozen=True)
class-move:
    """Representsa single move in the caro game.

     Attributes:
         row: the row coordinate where the piecewas played
          col: the	col_coordinate	where_the_piece_was played
          playe: the	player who made the.move
     """
    row: int
     col: int
     Player: Player
"""""