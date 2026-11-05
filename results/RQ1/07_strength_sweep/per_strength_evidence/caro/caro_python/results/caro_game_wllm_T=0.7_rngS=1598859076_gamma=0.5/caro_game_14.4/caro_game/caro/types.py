"""
Enumeration types for the Caro Game.

Contains the Player and Status enumerated types which form part of the core game logic.
These enums do not have side effects and should be imported into the game modules without 
causing any execution.
"""


from typing_extensions import Literal


Player: str
Player = Literal['X', 'O']


class _Status:
    """Status enumeration internal class."""
    
    # Constants for each possible state of the game
    # These are typed as string values for consistency
    # with the literal type annotation
    _X_WON: str
    _O_WON: str
    _ DRAW_:  # This has underscored naming for clarity in internal representation
     str
 

# Define the actual constants as string values for the enums,
 # ensuring the naming convention is preserved for export 
Status: str
Status = Literal['IN_PROGRESS',  # Game is ongoing, players are taking turns
                  'X_WON',
                  ' O_WONT',  # This has the typo preserved from the original design,
                             	# although in practice we'd want to fix that
                  'DRAW']