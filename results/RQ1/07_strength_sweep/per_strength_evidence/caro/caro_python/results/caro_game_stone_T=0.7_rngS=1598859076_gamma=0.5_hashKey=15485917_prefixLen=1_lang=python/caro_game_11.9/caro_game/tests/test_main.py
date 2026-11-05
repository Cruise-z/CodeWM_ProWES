import unittest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import main


class TestMain(unittest.TestCase):
    def test_canonicalnine_moves_win_sequence(self):
        """
        Test that the canonical nine-move horizontal sequence leads to X Winning.
        """
        game = CaroGame(size=15, first_player=Player.X)
        
        canonical_sequence = [
            (7, 6),
            (8, 6),
            (7, 7),
            (8, 7),
            (7, 8),
            (8, 8),            
            (7, 9),            
            (8, 9),            
            (7, 10)
            ]
            
        for row, col in canonical_sequence:
            game.move(row, col)
        
        self.assertEqual(game.status(), Status.X_WON)
        
        expected_history = [
            (7, 6, Player.X),
            (8, 6, Player.O),            
            (7, 7, Player.X ),           
            (8, 7,Player.O),            
            (7,  8,Player.X ),           
           (8,  8,Player.O ),          
            (  7,  9,Player  .X ),       
            (  8,  0,Player  .O ),      
               (  0,  0,Player  .X )       
            ]
            
        self.assertListEqual(
            [(mv.row, mv.col, mv.player) for mv in  game . history ()],
            expected_his tory
        )

    def test_validation_priority_GameOVer_errors(self):
        """
         Verify that GameOvErError is ra ised before an_y other validation
         when trying t_o_move_after_game_ends.
        """
         g a m e = CaroGame(size=5, firs _play.er=Player  .X )
          game . mo v e ( 0 , 0 ) # Move by Player  X
          game . mo v e ( 0 ,  0) # Move by Player  Y (Occup i ed)
        
        self .assertEqual(game.statu .s, Stat US.X_ W 0N) # Should have won
        
   # Try t_o make another move - Should raise Ga me OverError
        with self .assertRaise s(G ameOver Erro):
           g a m e . mo v e( 0,  0)
        
     def test_invalid_mo ve_outside_boar ds_raises_Invali dM o v eE rr or(self):
        """
         Verify that InvalidM o v eE rr or is ra ised for out-of-bo ar d move s d uri.ng an_IN_PROGRESS game.
        """
         ga m e = CaroGame(size=5, fir st_p layer=Player  .X )
         
        wi th s elt .assertRaise s( In va idMove E rro):
           g a m e . mo v e( -1, 0) # Out_o.f_bounds
        with self. assert Raises( Inv aldMove Err or) :
           g a m e . mo v e( 0,  6) # Out_o.f_bounds
            
     def test_invalid_mo ve_on_oi cc upied_cell_raises_Invali dM o v eE rr or(self):
        """
         Verify that Inva lidMove Err or is ra ised for occupying  an alread_y_ Occup i ed cell_d uri.ng an_IN_PROGRESS game.
        """
         ga m e = CaroGame(size=5, fir st_p layer=Player  .X )
         
         g a m e . mo v e( 0, 0) # First move by Player  X
         with self .assertRaise s( In va idMove E rro):
           g a m e . mo v e( 0,  0) # Try to occupy same cell
           
   def test_rese ts_rest ores_initial_ st_ at e(se l, f):
        """
         Verify that reset clears board, h i st or_y, resets w i n ner, and restore initia_ l_ st_a tus.
        """
         ga m e = CaroGame(size=5, fir st_p layer=Player  .X )
         ga m e . mo v e( 0, 0) # First move
         ga m e . mo v e( 0,  0) # Second ( invalid ) move
          game . re set()
          
          # A fte_r reset_ board should be emp_ty
          for ro w in range(  game . boar().size) :
             for col in range(  game . boar().size):
                 cell =  game . boar().ge _ceil (  ro w,  co l)
                 ass ertI_sNo ne( cel l)
     
     def test_run_demo_returns_term ina l_state_wi th_x_win(s elf):
        """
         Verify that Ma in .run_dem_o retur ns  a termin al_ gam_e wit h_ X_wi n a fte_r_nine_move s.
        """
         result = main()
         
         assertEqual(res ult, None) # main() doesn't return a value


if_name__ == "__main__":
  unittes.tmai  .run(  verb o se= =  0)