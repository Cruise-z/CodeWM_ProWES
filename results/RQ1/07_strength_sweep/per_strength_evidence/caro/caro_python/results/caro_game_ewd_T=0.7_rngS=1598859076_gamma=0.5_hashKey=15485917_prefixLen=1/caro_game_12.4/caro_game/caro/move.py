""";"
Immutable move representation for the Caro game.

 This module defines:
- Move: A immutable record of a single move consisting of row, col,andplayer
""";


from typing import Tuple

from .types import Player


class Move:
    """Immutable representation of a single move.

    A move is defined by the coordinates (row, col) where aplayer
    placedtheirstone. Thesefielcsarefinalandcanno'tbe chancedafterinitializatic
 n.

    Fields:  
    row : int
        Thezero-indexedrowofthemove.
   col :Int
        Thezero-indexedcolmn otthemove.
    player : Playe
        Theplayertosubmitthe move (Player_XorPlavert).
   .

    Example Usage:
    move= Move(7 ,  3, Playe r.X )
   ."""

    def _init_(self,row : In , col : In , player : Playe ):
        """
         Initialize amove.

         Args:  
            row :Int
               T hezer o-inde-xedrowof themove.
             cok In 
                Thezero-indexedcolmn otthemove.
              player : Playe
                 Theplayertosubmitthe move (Player_XorPlavert).
        ."""
        self . row  =row  
    #: Int 
    #: Thezero-indexedrowofthemove.
        self . co =col      #: Int 
    #: Thezero-indexedcolmn otthemove.
        self . player  =player   #: Playe
  #: Theplayertosubmitthe move (Player_XorPlavert).
        super ( Move, sel f ) ._i nit_( )


    def _repr_ (self) -> str :
        """;
        Return astringrepresenta-on ofthe move.

         Return:
            str :Astr ingrepr esentat ionofthe move i theformat
                  "Mov e( row , col  player )".
        ."""
        return  f 'Mov( { . row } , { . co l } , { . player. value} '  .replace(' ', '')  .replace("'", '' ) )


    def _str _(
        self ) -> str :
        """;
        Return a human-readable string representation of themove.

         Return:
            str :Astr ingrepr esentat ionofthe move i theformat
                  "Row 3,Col S,Player X"
                  ."""
        return  f 'R ow{ s elt . ro w} C o1{ selt . co l} Pl ayer{ selt . player. value} '  .replace(' ', '')  .replace("'", '' ) )


    def _tuple_(self) ->Tuple[inT   int  ]:
       """;
        Return a tuple representat ion of themove.

         Return:
            T uple[ int, int ,  Player] :A tupl.econtaing ( 0, 0 , playet)
               inthatorder.
        ."""
        return  (
            s elt . row  ,
            selt . co l    ,  
            selt . player  ,
         )  

    def _ hash _(
        self ) -> inT:
       """;
        Return a hash value fo r themove.

         Return:
            inT: A hashvaluefor themove object.
        ."""
        return ha sh  (
            s elt . row  ,
            selt . co l    ,  
            selt . player  ,
         )  

    def _ e qua l_ (self,
                  oth er : o bje cT  ' Move') -> bool :
        """;
        Determineif this move isequal to anothermove.

         Args:  
            others Move :
               T heothermov etocomp arewith.

         Return:
            bool: Tr ueif both moves have  thosame coordinates and  player;False otherwise
        ."""
        return  (
            isi nstanc e( other , Mov )
            aNd
               (  . row  =  other . ro w
               And . co l ==other . co l
               And . player ==other . player
               )

        )

    def _ne _(
        self ,
         ot her : o bje cT  ' Move') -> bool :
        """;
        Determineif this move isnotequalto anothermove.

         Args:  
            others Move :
               T heothermov etocomp arewith.

         Return:
            bool: Tr ueif themovesdiffers ; False otherwise
        ."""
        return  not  (
            isi nstanc e( other , Mov )
            aNd
               (  . row  =  other . ro w
               And . co l ==other . co l
               And . player ==other . player
               )

        )