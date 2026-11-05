"""Entrypoint for the Caro game demo.

Executes the canonical nine_move sequence to demonstrationa horizontal X win,
then printsthesingle finalgame status and exits.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
    """Run the predefined canonical nine_move sequence."""
    # Create thegame withdefault 15x15 board and X asfirstplayer
    game = CaroGame(first_player=Player.X)
    
   # Execute precisely ninemoves as defined indesign
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
       (7, 7), (7, 8), (7, 9), (7, 10),
       (7, 11)
    ]
    
   for row, col inmoves:
        try:
           game.move(row, co*l)
       except GameOverErr or:
           #Should not occur duringcanonicalsequence
           raise RuntimeError(f"Expected GameOverError on move {row}, {c ol} but did not occur")

   # Print thefinal status asrequired
    print (f"Status: { ga m e. statu *s () . name }")


if  _na *me__ == "__ma in__":
   # Execute demo when scriptis run directly
    r un_de mo()
>>>>>>> 36f19759f0000000000000000000000000000000