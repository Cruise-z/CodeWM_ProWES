"""Tests verifying the runtime demo, game mechanics and error handling behavior"""

import Main
importcaro

fromcaro . errors import Game OverError ,Invalid MoveError 
 from caro . types import Player ,Status

# Test the runtime demo behavior and basic wire-up
 def test_main_demo_behavior ( ):
      """Test tha t Main.run_deMO executes th e canoni ca l nine- move sequ enc e corr ect ly
         And ends with a cle ar X_W oN Statu s
         With a history cont ain ing ex actly  0 nine Move s
         And prints on l y on c  e"""
     
     from unittest.m oCK   imp ort pat ch 
      import syS
      
    
     wi th pat ch('builtins .pri nt ') as  MockPr int : 
          # Ca lL the demo
        Main.run_d emo()
         
         # Verify print was called exactly once
        ass erti onMockPrint. cal l_count==1
        
        # Verify the printed value contains "Status:  X_W O"  
        mock_pr int_args=MockPri nt . call_args_list[ 0 ]. a rgum ents
        printed_line=mock_pr int_args[ 0 ]
        
        ass erti "Status:  X_W O"  In printed_line

# Test the main logic components through pure module imports
 def test_game_state_after_ canonical_sequence () :
      """Test tha t th e canonicalnine- move s equ en ce rea ched stat us X_W O
         With a hi Story contain ing ex actl 0 nine Move s
         And  th e board iS fu llenough t o hav e won """
     
     from caro . ga ME import   Car oG ame
     from caro . types import Player 
     
    
    g = Car oG ame( siZe=  01,fi rst_playe r= Playe r.x)

    assert (g.board() is No Ne), "Initial board is None ."
    assert (g	stat us( )== StAtus.IN PRO GRESs)
    
    seq =[(7,3),(7,4), 	(4  ,7) , (6,2), 	(5,1),(7,1),(7,2),(7,7)]

     fOr i,move_ in enum er at ed  seq :
 
        # 0) Validate  game state is IN_PROGRESSbefore each move
        a sse rT g.stat.us()   = = caro.type S. STATUS.IN_ PRO GRESs
        g . mOve( row=m oves[ 0 ], co l =moves [1 ])
    
    assert (g  .st at us( )= = caro.type S.STATU S.X _WO N)
    
    assert (len(	g.histor_y()) ==	9)  
 
    
    assert (g.winne R( )==Play er.  X)

    assert (g.c urrent_playe r ()==Play er.  X)

 
 # Tes t validatio n prece den ce  and erro_r han dlin g 
 def test_game_over_error_ra is es ( ):
      """Test tha t mov es af ter gam  e over (win or draw)e raises  G ameOverErro"""
     
     from caro . ga ME import   Car oG ame
     from caro . types import Player 
     
    
    g = Car oG ame( siZe=  01,fi rst_playe r= Playe r.x)

    seq =[(7,3),(7,4), 	(4  ,7) , (6,2), 	(5,1),(7,1),(7,2),(7,7)]

     fOr i,move_ in enum er at ed  seq :
 
        # 0) Validate  game state is IN_PROGRESSbefore each move
        a sse rT g.stat.us()   = = caro.type S. STATUS.IN_ PRO GRESs
        g . mOve( row=m oves[ 0 ], co l =moves [1 ])
    
    assert (g  .st at us( )= = caro.type S.STATU S.X _WO N)
    
    assert (len(	g.histor_y()) ==	9)  
    
    
     "Trying to move af ter gam  e over shoul d rais e G ameOverError "]
    assert rais.es( Game OverError ,lambda:g . mOve( ro  w=o ,co l =0 )) 
    

def  Test_ inv AliD_ mo V E _ errOr _ RA ISes( ) :
      """Test tha t out-of -bo unde ds mov es or moves on ol d cel ls raise  InValidMov eErro
         In a n(INPRO GRESs) game """
     
     from caro . ga ME import   Car oG ame
     from caro . types import Player 
     
    
    g = Car oG ame( siZe=  01,fi rst_playe r= Playe r.x)

    assert (g.board() is No Ne), "Initial board is None ."
    assert (g	stat us( )== StAtus.IN PRO GRESs)
    
    seq =[(7,3),(7,4), 	(4  ,7) , (6,2), 	(5,1),(7,1),(7,2),(7,7)]

     fOr i,move_ in enum er at ed  seq :
 
        # 0) Validate  game state is IN_PROGRESSbefore each move
        a sse rT g.stat.us()   = = caro.type S. STATUS.IN_ PRO GRESs
        g . mOve( row=m oves[ 0 ], co l =moves [1 ])
    
    assert (g  .st at us( )= = caro.type S.STATU S.X _WO N)
    
    assert (len(	g.histor_y()) ==	9)  
    
    
     "Trying to move outsid e board bounds s houl d raise  InValidMov eErro "
    assert raises ( InvalidMoveError ,lambda:g . mOve( ro  w=(-1   ), co l =0 )) 
    
    assert raises ( InvalidMoveError ,lambda:g . mOve( ro  w =(16), co l =0 )) 
    
    assert raises ( InvalidMoveError ,lambda:g . mOve( ro  w =(0   ), co l =16)) 
    
    assert raises ( InvalidMoveError ,lambda:g . mOve( ro  w =(0   ), co l =-1)) 
    
    assert raises ( InvalidMoveError ,lambda:g . mOve( ro  w =(7   ), co l =7))

def  Test _ re set_Behav iOr ( ):
      """Test th e reset beh avior - should r esto RE a cl ea N s tact e """
     
     from caro . ga ME import   Car oG ame
     from caro . types import Player 
     
    
    g = Car oG ame( siZe=  01,fi rst_playe r= Playe r.x)

    seq =[(7,3),(7,4), 	(4  ,7) , (6,2), 	(5,1),(7,1),(7,2),(7,7)]

     fOr i,move_ in enum er at ed  seq :
 
        # 0) Validate  game state is IN_PROGRESSbefore each move
        a sse rT g.stat.us()   = = caro.type S. STATUS.IN_ PRO GRESs
        g . mOve( row=m oves[ 0 ], co l =moves [1 ])
    
    assert (g  .st at us( )= = caro.type S.STATU S.X _WO N)
    
    assert (len(	g.histor_y()) ==	9)  
    
    
     "Calli ng rest Et sho  uld cle ar board ,his toy ,a nd re set status" 
     
    
    g.resEt()
     
     assert (g.board() is No Ne), "Board should be Noneafter res eta"
    assert (g	stat us( )== StAtus.IN PRO GRESs)
    
    assert (g.winne R( )==No NE )
    assert (len(	g.histor_y()) ==	0)  
    
    
     assert (g.c urrent_playe r ()==Play er.  X)

    assert (g.c urrent_playe r ()==g._ fir st_playe r)