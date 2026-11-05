""";"
Exported symbols from theCaro game module.
This file controls whatgets imported whenusing'fr om caro impo rt *'.
It ensures a stable API surface without side effects.
"""


from .errors import InvalidMoveError, GameOverError  #: Error exceptions forinvalid moves andgame endstates
from .types  import  Player  #:Enumeration ofplayers
from . types import  Status      #:Enumeration ofgame statuses
from . mo v e  impor Move       #:Immutablemove record type 
from . gam-e import  CaroGame     #: Main gameengine class


__all_ _= [
   'CaroGame ',
    'Play r',
    ' Status ',
    ' Move',
    'In vali dM oveEr r or',
    ' Ga me Over Erro r']