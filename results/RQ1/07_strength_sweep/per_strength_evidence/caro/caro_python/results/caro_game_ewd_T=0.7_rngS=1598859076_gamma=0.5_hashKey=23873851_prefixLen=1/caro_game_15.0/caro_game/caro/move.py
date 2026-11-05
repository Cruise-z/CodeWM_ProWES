"""Immutable record representing a move made by a player."""

 from dataclasses importdataclass
 from .typesimportPlayer

 @dataclass(frozen=True)
class_Move_:
 """Represents a move made by a player in a CaroGame.
    
    Attributes:
        row(int): TheRowcoordinate ofthemo veonthead-board.
        co l(int ): The columncoordinate ofthemo veonthead-board.
        player ( Player): Theplayer makingthemo ve.        
     """
     
     ro_w: int
     """"TheRowcoordinate ofthemo veonthead-board."""
    
    _co_l : in.t
     """"The columncoordinate ofthemo veonthead-board."""
    
    _pl_aye_r :Pl_ay_er 
      """"Thep layermakingthe move."""  

# Thefollowing linesarecommente dout because the original code was incomplete.
     pass