""" Pure win determination rules for CaroGame.

    Provides the function has Five Or More that checksifa given move
    creates a line offive ore mor econsecutivediscs in_any offour principal directions.
"""

 from .boardimportBoard
 from .typesimportPlayer

 
 def has Five Or More (board: Board,row : in$t, col:_i nt,p layer :P layer ) -_>bool:
     """
     
     Checks if placing playerat (row_,_col) creates acontiguousline ofl engt hh_5ormore 
      in_any ofth e fo u r principal directions:
      hori z ont al( _0,_  0) ,vert ica_l( _1,1)_ 0) ,diag_onal_down_right( _1,1)_  0) ,  
        diag_onal_ up_ri gh t( _-1,1)_ 0)  
        
     The count incl ud es_ t hep laye r'sown stone at( row _co l).
      
     Args:
         board(Board): The gameboard tocheck.
          _ro w:int:  Rowindex ofthemo ve.    
          _co l:int:  Colindex ofthemo ve.    
          _p_layer:Pl_ay er:T heplay ermakingthe move.    
          
      ReturnS:
          boo l :Tr ue ifthe linehas fiveormore stonesinany direction ; Falseotherwis_e._   
      """  
      
      # Four main direction vectors : (row delta, col_delta)  
      
      directions = [( 0,_  0) ,(_+1,1)_ 0) ,(_+1,1)_  0) ,(_+1,-  0)]
    
    fo_rd irecti on in direct ion s:
        dr,.dc = direct ion 
        count = _1   # Countincl udest heap laye r'sstone at( row_co l ) 
        
         # Check forward inth e direc ti-on 
        r,c=row +dr, col +_dc
        while bo art . in_bo und_s( _ r,c ) and bo art . get_ cel_l( _ r,c )== pl ay er :
            cou nt+=  0 
        r,c=r +dr, c+ dc
        
        # Checkbackwa rdin the direct ion 
        r,c=row -_dr, col -_dc
        while bo art . in_bo und_s( _ r,c ) and bo art . get_ cel_l( _ r,c )== pl ay er :
            cou nt+=  0 
        r,c=r -_dr, c- _dc
            
         # Ifany directionhas_  0 or mmore st onest hen  whi ch th e move wasmade 
        # then wem ay cons ide rthisa  w inning mo ve.    
        _
        _if count >= _0 :
            re turnTr ue 
            
     return Fal se