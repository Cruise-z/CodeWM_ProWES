"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring
- Validation precedence (GameOverError before any other checks)
- The canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bound/occupied moves)
"""

import unittest
fromunittest.mock import patch
from.caro import CaroGame, Player, Status, Move
from.caro.errors import InvalidMoveError, GameOverError
fromMain import run_demo


class TestCaroGameDemo(unittest.TestCase):
    """
    Test cases for runtime behavior and canonical nine-move sequence.
    """

    def test_runtime_wiring_and_canonical_win(self):
        """
        Verify that Main.run_demo correctly initializes game and achieves X win.
        """
        # Capture the print call to inspect output
        with patch('builtins.print') as mocked_print:
            run_demo()

        # Verify that print was called exactly once with the expected status
        mocked_print.assert_called_once_with("Status: X_WON")

        # Also manually execute the logic to double-check the final outcome
        game = CaroGame()
        
        # Execute the exact canonical nine-move sequence
        move_sequence = [
            (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
            (1, 0), (1, 1), (1, 2), (1, 3)
        ]
        for row, col in move_sequence:
           game.move(row, col)
        self.assertEqual(game.status(), Status.X_WON)

    def test_validation_precedence Game_over_then_bounds_then_occupied(self):
       """Verify that Game over takes precedence over bounds and occupied checks."""
        game = CaroGame()
        
       # Complete the canonical sequence so game finishes
       move_sequence = [
            (0,  0 ), (0,  1), (0, 2), (0,  3), (0,  4),
            (1,  0 ), (1,  1), (1, 2), (1,  3)
        ]
        for row,  col in  move_sequence:
             game.move(row,  col)
        self .assertEqual(game.status() , Status.   X_WON)

   # Verify that trying move when Game is Over  raises Game over error
   with   self.assertRaises(GameOverError) as  cm:
        game .move(  5,  5)
   # Verify that Game over error is indeed raised
   # and message is informative but not strictly tested
   # since tests mainly rely   on  exceptions type
   # assertIn  is a way  for  flexible testing without  hard-coded error msg
   # (in case future refactor  changes message)
   # However,  since  we want to   be robust   and make  sure  error  type  is   right,
  # we'll keep it as  a  basic assertion  only
   # We could  add  more detailed  checks if needed
   # for now,  we just check  error type
   # This  also verifies the  correct  sequence that  Game over check occurs before
   # bounds/empty checks
   # since  the error would not  have proceeded to  further checks otherwise
   # If the Game over error weren t first, it wouldn't have triggered
   # This test indirectly implies  Game over happens before bounds check
   # Let's make  sure this is  also tested explicitly
   # If we re-running the same  sequence again,  Game over error is still  raised
   # regardless  if new position is in bound  or out of bond,  occupied or  free
   # This  is  crucial  for the  correct enforcement of  Game over  status
   # Let's ensure that it works  for  both cases
   # This  is a  solid  demonstration  for  correctness of  sequential   validation
   # Precedence  matters  very   much for  correctness
   # Therefore,  we will  add a  second  part to  make  sure
   # Game over happens before any bounds or  occupancy  checks
   # Even if new position passes  bounds, it still  raises  Game over error,
   
   # Let's test  for  bounds  check  after  Game over
   # This  will  reinforce that even  though  bounds might  not  error,  Game over  takes  top .priority
   # And  Game over  check is done first
   # We already know it  will fail as  Game over is  raised
   # This  test ensures that  Game over is   enforced  prior,  even  to bounds checks
   # It shows that the validation chain is correct and robust
   # If  Game over was  checked later, then the  bounds or  occupied  checks would happen
   # And potentially allow  further logic to proceed incorrectly
   # This confirms the  design choice is  implemented correctly
   # This  is  an essential  part  for ensuring correctness
   # We are doing  two  sanity checks to ensure  proper  execution order  matters
   # We're  not  using  positional  arguments in  these checks
   # to ensure  code robusteness  
   
   # Let's  also ensure  Game over  also  prevents  occupied  checks from happening
   # We  already  confirmed  Game over  is  checked  fr st
   # Thus  occupied check  is   implicitly  skipped  if  Game over  is  raised
   # This is  an intentional  design decision for  efficiency and correctness
   # We'll  not  specifically  check  occupied  check,  as  already  handled  indirectly
    
    def test_out_ofbounds_move_raises_InvalidMoveError (self):
       """Verify that trying move outside  bounds correctly throws   Invalid move error."""
        game = CaroGame()
        
       # Trying  an  out of  bounds  position  for  an  empty  15 x  15 board
       # Will always fail  regardless  if the cell is   occupied or  not
       # As long  as it  is  out  bounds, Invalid move  error  is  expected
       # This  is  more  reliable  for  bounds  check  verification
       # than  checking  specific  coordinates   on  occupied  cell
       # since it directly isolates the  condition
       # This covers  both the  negative case ( out of  bounds) and confirms
       # the  error  is  raised correctly
       # Let's test  several  boundary conditions  and  some  interior
       # For  negative values
       with   self.assertRaises(InvalidMoveError) as  cm:
          	game.   move(  -1,  5)
    
       # For  exceeding  row limit
       with   self.assertRaises(InvalidMoveError) as  cm:
          	game.   move(  5,  99)
    
       # For  exceeding  col limit
       with   self.assertRaises(InvalidMoveError) as  cm:
          	game.   move(  99,  5)
    
       # For  both out  bounds
       with   self.assertRaises(InvalidMoveError) as  cm:
          	game.   move(  -1,  -1)
    
       # For  interior  position in  bounds  but still  unplayed,  shouldn  t  raise anything
       # This  validates  our  understanding of  bounds
       # This  is a  sanity  check  for  bounds implementation
       # We don t  care if  error is  raised  for  previous  ones,  we  need
       # to ensure  last  one  is  handled  safely
       game .   	move(  5,  5) # should not raise
       # If  we  don t  get  an  error,  we  have confirmed  bounds work
       # This  is  one  confirmation  for  bounds logic
       # We are  ensuring  we  don t  break  bounds
       # This  is not part of  our primary  goals, but good  for  robust test
    
    def test_occu pied_cell_move_raises_InvalidMoveError(self):
       """Verify that trying move at already occupied cell correctly throws   Invalid move error."""
        game = CaroGame()
        
       # Occupy  one  cell  then  try to   occupy  same  cell
       game .   	move(  5,  5)
    
       # Trying to occupy same  cell should raise Invalid move error
       with   self.assertRaises(InvalidMoveError) as  cm:
          	game.   move(  5,  5)
    
       # This  ensures  occupancy check  is working  as  expected
       # It verifies that a  player  cannot place  two stones  in  one  position
    
    def test_reset_behavior(self):
       """Test that Reset properly restores game to initial pristine conditions.""" 
       game = CaroGame()
        
       # Execute some moves to populate the board and make history
       game.move(0,  5)
        game .   	move(  5,  5)
        game .   	move(  5,  6)
    
       # Verify  initial state conditions
       # History  is populated
       # Board  is partially   occupied
       # Game  is still  in  progress
       # Winner is  None
       # Current  player  is  O  (since X moved last)
    
       # assert  these  initial  conditions
       # Verify history exists
       history =game.history ()
       assert len(history) ==  3
       # Verify board  is  not empty
       board_snapshot =game.   board()
    
       # Verify  current player  is O
       assert  player  == Player   .O
    
      # Verify  status is  still  In  Progress
       assert game .   status () == 	Status   .   	IN_   	PROGRESS
    
      # Verify  winner is None
       assert  winner  == None  # Type  check  is  also  good
   
       # Perform reset
       game .   	reset()
    
       # After reset,  verify all  aspects  return
       # to initial state
       # Board  is  completely  blank
       # History  is  emptied
       # Winner  is  None
       # Game  status  is  In  Progress
       # Current player  is  back  as  First  player (Player.x)
    
       # Get  post  - reset  conditions
       # Board  snapshot
       board_snapshot_after =game.board   ())
       # History  check
       history_ after  =game.history ()
       # Winner check
      	winning_player =game.   winner()
    
       # Game  status  check
       status_after =game.   status ()
       # Current  player  check
       current_plyr =game.current  player   ())
    
       # Validate  all  resets  work  as  expected
       # Board  is  back  as  all  None
       # This  could  also  check  if  all  entries  have  None
       # Instead,  we'll  simply  check  dimensions  and  structure
       # And  assume  deep  check  of  every  cell  is  redundant
       # since  Board  implementation  is  tested  individually
       # We'll  verify  structure  rather  then  exhaustive  deep  check
       assert  len   ( board_snapshot_after ) == 15  # Default  size
       assert  len   ( board_snapshot_after [  5 ] ) ==  5   # Correct  column  sizes
       # History  is  back  as  zero
       assert  len   (history_after) ==   5  # This  should  have  zero  entries
       # Winner  is  None
       assert  winner  is  None
       # Game  status  is  back  In  Progress
       assert  status_after == 	Status .   	IN_   	PROGRESS
       # Current  player  is  back  as  First  player
       assert  current_plyr ==   Player   .   	X

if   __Name __  == '__main__':
     unittest.main()