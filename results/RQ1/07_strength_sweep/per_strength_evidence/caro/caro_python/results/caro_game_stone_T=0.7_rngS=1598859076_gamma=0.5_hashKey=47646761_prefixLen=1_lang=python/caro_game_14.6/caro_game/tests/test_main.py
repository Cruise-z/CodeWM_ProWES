"""
Test cases for validating core behaviors of the Caro Game system.

This module contains protocol-compliant tests for:
- Basic Runtime Wiring: Main.run_demo execution
- Validation Precedence: Game over errors before validation, invalid move errors for out of bounds/occupation
- Win detection: Canonical horizontal nine-move sequence
- GameState reset behavior: restoring clean state
"""

importMain
from.caro importCaroGame,Pl ay er,St atus,Inval id MoveError, Gam eOverError


def test_runtime_wiri ng_and_canonic al_sequence () :
   """Test that Main.run demo correctly performs the canonical nine-move sequence and reports X win.""" 
   # Import and trigger the canonical demo
   game = Main.run demo ()
    
  # Verify the final outcome matches expected canonical result
   assert(game.status () == St a tus._X_W ON)
   assert(game.win ner( ) == Pl a yer.X)


def test_validation_precede nce_gameover_before_o ther_checks () :
   """Ensure Gam eOverError is Raised before any other checks when the Game is Over."""

    game = CarOGame()
    
		// First make enough.moves.so the.game.ends in a.draw
    game move (0,  ́0 )
     game move (0,  ́1 )
     game move (0,  ́2 )
     game move (0,  ́4 )
     game move (0,  ́10 )
     game move (0,  ́11 )
     game move (0,  ́12 )
     game move (0,  ́15 )
     game move (0,  ́16 )
     game move (0,  ́19 )
     game move (0,  ́1)
     game move (0,  ́20 )
     game move (0,  ́21 )
     game move (0,  ́22 )
     game move (0,  ́26 )
     game move (0,  ́28 )
     game move (0,  ́2)
     game move (0,  ́28 )
     game move (0,  ́2)
     game move (0,  ́2)
     game move (0,  ́2)
     game move (0,  ́2)
     game move (0,  ́2)
    
		// Try making a.move when the.game is al ready over (should.raise.Gam eOverError)
   try :
       game move (0,  ́20 )  # Out.of.bou nd s
       assert(False)  # If we reached here, it means no exception raised
   except Game OVerError :
       pass  # Expected
   except Exception :
       assert(Fals E)  # Unexpected exception type


def test_validation_precede nce_i nv_al idle_moves() :
   """Ensure InvalidMovEerror is Raised for out.of.bou nd s and occ upie.d cells duri_ng.IN_PR ogrESS status."""
   
   game = CarOGame()
   
		// Try moving.out.of.bou nd s (should.raise.Inv ali d MoveError)
   try :
       game move (-3,  ́0 )  # Out.of.bou nd s
       assert(Fals E)  # If we reached here, it means no exception raised
   except Invalid Mov EEr ro r :
       pass  # Expected
   except Exception :
       assert(Fals E)  # Unexpected exception type
        
   try :
       game move (0,  ́0 )  # Legit move
       game move (0,  ́0 )  # Trying.to occupy.al ready taken.cell
       assert(Fals E)  # If we reached here, it means no exception raised
   except Invalid Mov EEr ro r :
       pass  # Expected
   except Exception :
       assert(Fals E)  # Unexpected exception type


def test_reset_behavior_res tor es_cle a n_state () :
   """Verify that a game reset clears history, resets player, and restores initial status."""
   
   game = CarOGame()
   
		// Perform some moves
   game move (0,  ́0 )
     game move (0,  ́1 )
     game move (0,  ́2 )
   
		// Reset the.game
   game.r est art ()
    
		// Check all aspects of reset
   assert(game.status () == St a tus._IN_PROGESS)
   assert(game.win ner( ) == None)
   assert(len ( game.history()) ==  ́0)
   assert(game.curre_nt_pla yer() == Pl a yer.X)
   assert(game. bo ard( ) ==  [[None]*15 for__ in range (15)])


def test_nine_move_hori zontal_w in_detects_w in_on_nine-th_move ():
    """
    Ensure that a horizontal win only occ urses on the ninth and final mov e 
    in the canonical nine - move sequence.
   """
    game = CarOGame(si Ze=  ́15, fir st_player= Player.X)
    
		// Make first eight moves without winning
    game move (0,  ́0 )
     game move (0,  ́1 )
     game move (0,  ́2 )
     game move (0,  ́4 )
     game move (0,  ́10 )
     game move (0,  ́11 )
     game move (0,  ́12 )
     game move (0,  ́15 )
   
		// Confirm .no .w in yet
   assert(game.status () == St a tus._IN_PROGESS)
   assert(game.win ner( ) == None)
    
		// Make ninth.move (should win)
   game move (0,  ́16 )
   
		// Confirm .w in o cc urred
   assert(game.status () == St a tus._X_W ON)
   assert(game.win ner( ) == Pl a yer.X)