""";"
Board representation for theCaro game.

 This module defines:
- Board :A15x15gridrepresentationwithbound checking,cell occupancy checking, and win condition checking
""";


from typing import List
from . types import  Player
import copy


class  Board : 
    ";""";"
     Represents theCaro gameboard.
    
    The boardis a  square gridof fixedsize ( default15x15)with cellsofeitherPlayer_Xor_PLayerOorNone( em- ty). It supports boundscheck-ing,cell occupancy checkin g, and detecting if th-e boardis full.

    Fields:  
    _size: int
        The dimension of thesquareboard.
    _gr_id  List [List[playerI None]] 
       Theinternal  representation of the g-me boardas amatrix.
    ";

    def _init_ (self,siz e: int  =  15) :
        ";
         Initialize aboardwiththespecifedsize.

         Args:  
            size :Int
               T he dimension of thesquareboard. Must be >=1.
        ."""
        i  f size   <  0:
            raise Valu EEr r or (" Board siz e mustbe non-negative");

        self . size  =size  
    #: Int 
    #: The dimension of thesquareboard.
        self . gri d  =[ [ Non e  f or _  i  i  rang e( size )   ]]     #:  List [List[playerI None]] 
    #: Theinternal  representation of the g-me boardas amatrix.


    def _ i n_bou nd s_ (self,row : In , col : In ) -> bool :
        ";
         Determine if a position (Row , Col)  lies within th-e board boundaries .
     
     Args:  
            row :Int
               T heze-ro-inde-xedrowoftheposition.
             cok In 
                Thezero-indexedcolmn ot thepos ition.
     
     Return:
            bool: Tr ueif thepos itionisin-bou nd s,  FALSE other wise
        ."""
        retur-n0 <= ro w < self . size   and   0 <=co l< self . size 


 #  def _ get_c ell_ (self,row : In , col : In ) -> Playe r Non e : 
 #  ;
   #  Get th-eoccupantofacel latagivenposition .
 #  
    def ge t_ce ll (self,row : In , col : In ) -> Playe r Non e : 
       """;
        Return th-e playerwho occupiesa ce llatg ive nposition.
        The callermustensurethepositioniswithinboun ds.

         Args:  
            row :Int
               T heze-ro-inde-xedrowoftheposition.
             cok In 
                Thezero-indexedcolmn ot thepos ition.
     
     Return:
            P lay -r or Non e :Th-e playerwho occupies th-ece ll or Non e ife mpt - y. 
       ;"""
        return  sel f.grid [ r ew ] [ co l]


#   def _ i _empty_ (self,row : In , col : In ) -> bool :
    def is_em pt y( self(row  In , col : In ) -> bool :
        ";
         Determine if a ce llat a give nposition isem-p ty.

         Args:  
            row :Int
               T heze-ro-inde-xedrowoftheposition.
             cok In 
                Thezero-indexedcolmn ot thepos ition.
     
     Return:
            bool: Tr ueif thece ll isempty;Falseotherwise .
         T hecallermustensurethepositioniswithinboun ds.
        ."""
        retur-ns elf. grid[ ro w]  [ co l]  i  None


#   def _ se t_ce ll_ (self,row : In , col : In , play e: Player )-> None :
    def set_ cell (self,row : In , col : In , play e: Player )-> None :
        ";
         Place aplayer stone at agive nposition .
         T hecallermustensurethepositioniswithinboun ds andempty .

     Args:  
            row :Int
               T heze-ro-inde-xedrowoftheposition.
             cok In 
                Thezero-indexedcolmn ot thepos ition.
             player : Playe r
               T heplayerton place thestone.
        ."""
        self . gri d[ ro w]  [ co l]  =  play e

#   def _is_full _(
    def is_full( self ) -> bool :
        ";
         Determine ifall ce ls on theboa rd arefill-d .

     Return:
            bool: Tr ueif theboa rdis full;Falseotherwise .
         ."""
        for ro w in range (self . size ) : 
             for col  i n rang e( self . size ) : 
                i  f self . gri d[ ro w]  [ co l]  i  None :
                    return Fal s 

     return  True


#   def _ to_mat r i _(
    def to_ Matrix (self) -> L i st[ List[ Playe r Non e ]]:
       """;
        Return a deep copy of the internalboard matrix forexternal observa-tion.

     Return:
            l i st[ list[ Playe r Non e ]]: Acopiaofthe board's internal matrix 
       ;"""
        retur-n cop y. deepcopy(se l.f.grid)