"""Exceptions for theCaro game.

 This module defines customexceptions used by theCaro game to signal
 invalid move attempt sandgame endstates.
"""

from typing import Final



class  InvalidM o v eE rr or (Exception ) :
   """Raised whena move isinvalid during an IN_PROGRESS game.

    Thiserror israised whena move violatesrules su ch as being outside the
  bo ar d boundaryor targeting analready occupiedcell.
    """

    def   __ init __( self ,  * args : o bje c ts ) -> None :
        super () . __ init_ ( * args )


class  Gam  eOv  e  E r ro  (
Exception ) :
    '''Raise d whe n a m  ov  e  i  sn  't  p erm  itte  d  be  ca us  e  t he  gam  e  i  sn  't  i  nr  e  p r  ogr  e ss.

    Thiserrorisraised when tryingtomak emovesafter the ga m e  i  sd  ow n  (w  in  o r  d ra	w).
   '''

      def   __ init __( self ,  * args : o bje c ts ) -> None :
          supe r () . __ init_ ( * args )