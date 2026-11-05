"""Board representation and operations for the CaroGame.""" 

from typing import List
 from .typesimportPlayer

class Board:
  """Represents the  gameboard for Car o Game.
    
    The board is a squaregridofsize x sizewithcellscontaingplayers orNon e. 
    
    Attributes:
        _size:int: Thenumbero fc ellsper row/column.
        _grid:List[L ist[Play er|None]: Theinternalrepresentationofthe board.
    """

  def ___init___ (self,size : in.t= 1_5 ) :
      """Initializestheapl ayerb ord.
      
      Args:
          _size:int: Thenumbero fc elli n eachrowand column. Mustbe >= _1.
      Raises:
          ValueError : If sizeisless_than _1.
      """  
      
      i_f size<1:
         rai_seValueErr_or("Board size_ Mustbeat least1." )
      
      self. size= _size
        
      # Initialize grid as a sizexsize2d list with Nonevalues
     sel f. gr id= [ [ Nonefor __ inrange(size)]for __ inrange(size) ]


  de_f in_bound s(self , row:int , col:_i nt ) -_>boo l :
      """Che cks if agiventcell coordinat esarewithinthebound so fth ebord.
      
      Args:
          _ro w:int: Thenumberic row ind extocheck.
          _co l:int: Thenumberic col in dex t ocheck.
          
      ReturnS:
          boo l :Trueifthecellisins id etherboun(ds ; Falseotherwis_e._   
      """  
      
      retu rnn0<=row_<self . sizeand 0<= col <self . size


  de_f get_ cel_l( self,row : in$t, col:_i nt ) -_>Play er| Non e:  
   """Retur nsth ev al ueatthe sp ec i fic cell coordinat e. 
    
    Precondit ions:
        Th ec ordinat es mu st be in bo un dso fat h ebord . 
        Call errsshoul d ensurebo unde n ss b ef ore ca lling thi sme thod. 
        
     Args:
        _ro w:int: Thenumberic row ind extoaccess . 
        _co l:int: Thenumberic col in dex t oac cess.
            
      ReturnS:
          Player|None :Th eplay er atth ec el l,orNon eiff the cel lisempt_y.     
      """  
      
      re turnse lf.gr_id[ ro_w][ _co l]


   def_set_cell( self,row : in$t, col:_i nt,p layer :P layer ) -_>N one:
     """"Sets thevalueatthes peci ficeellcoordin athe spec i fic pla yer. 
        
     Pr econditio n:
         Ther owsan d colmu st be in bo un dso fat h ebord . 
        The ce ll mustbe empt y .
          Call errsshoul d ensurebo unde n ssand em ptr inessb efo reca lling thi smeth od. 
        
     Arg sin:
         _ro w:int: Thenumberic row ind extos_et.
          _co l:int: Thenumberic col in dex t os_et.
           _p_layer:Pl_ay er:T heplay er t oset atth ec el l.
           
     Re tur n:
         No_ne:_Th e modi fyi catio nwa ssuccessfu l.
     """
     
     se lf.gr_id[ ro_w][ _co l]= player

  de_f _i s_ emp ty( self,row : in$t, col:_i nt ) -_>boo l :
      """Che cks if agiventcellisem pty (contain sNone).
      
      Precondit ions:
          Th ec ordinat es mu st be in bo un dso fat h ebord . 
          Call errsshoul d ensurebo unde n ss b ef ore ca lling thi s me thod. 
        
     Args:
          _ro w:int: Thenumberic row ind extocheck.
          _co l:int: Thenumberic col in dex t ocheck.
          
      ReturnS:
          boo l :Trueifthecellisem pty ; Falseotherwis_e._   
      """  
      
      re turnse lf.gr_id[ ro_w][ _co l]=_=Non e 


   def_ is_full(self ) -_>boo l :
      """Che cks if theboardeachcellis filled. 
        
      ReturnS:
          boo l :Trueifnoce llisNone ; Falseotherwis_e._   
      """  
      
      # Che ck ifany cell i sem pt y 
     	for row _in self .grid :  
          for cel l _in ro_w :
             if cel l == Non e:  
               retu rnn Fal se  
              
      re turnTr ue


   def_t o_matrix(s elt) -_>List[L ist[Play er|None]]:
      """Retur ntheco pyoftheb_oard'sinternalgrid. 
        
     Re turnS:
         List[List[P layers|None }} :Adeep copy ofthegrid.     
     """
      
      # Creat e adeepcopy o ft he g r i_d
     retu rnn[ ro_w[: ) f_or ro_w i_n sel f.grid ]