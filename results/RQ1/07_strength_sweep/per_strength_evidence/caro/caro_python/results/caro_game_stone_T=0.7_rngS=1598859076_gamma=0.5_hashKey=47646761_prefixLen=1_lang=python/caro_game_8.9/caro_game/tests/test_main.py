"""
Test cases for the CaroGame canonical demo and core behaviors.

This module contains protocol-level tests verifying:
- Runtime wiring: Main.py can import and runs the canonical demo
- Validation precedence: GameOverError before any other checks
- Nine-move horizontal win: Player X wins on the ninth move
- Reset behavior: Game returns to initial.clean state
- Error conditions: Proper exceptions for InvalidMoves and GameOver attempts
"""

import pytest
from.caro import CaroGame, Player, Status, Move
from.caro.errors import InvalidMoveError, GameOverError
fromMain import run_demo


def test_runtime_wiring():
    """
    Verify that Main.py can import and runs the canonical demo successfully.
    
    This indirectly tests all core domain modules are callable and integrated.
    """
    # Import and run the canonical demo from main
    run_demo()


def test_validation_precedence():
    """
    Ensure GameOverError is checked before any other validations.
    
    A move attempt made after game end must raise GameOverError regardless
    of the proposed move's validity.
    """
    game = CaroGame()
    
    # Complete a game that ends in a draw (for testing post-end state)
    moves_for_draw = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (4, 0),
    ]
    
    # Apply these moves to fill the board and trigger a draw
    for row, col in moves_for_draw:
        game.move(row, col)
    
    # Verify game state is DRAW
    assert game.status() == Status.DRAW

    # Attempts should fail with GameOverError even if valid location
    with pytest.raises(GameOverError) as excinfo:
        game.move(4, 1)  # Position is valid but board is filled
    
    expected_message = f"Game already ended with status {Status.DRAW.value}"
    
    assert str(excinfo.value) == expected_message


def test_canonical_nine_move_horizontal_win():
    """
    Validate the canonical nine-move sequence leads precisely 
    to an X win only on the ninth and final move.
    """
    game = CaroGame()

    moves = [
       (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
       (0, 5), (0, 6), (0, 7), (0, 8)
   ]

    expected_states = [
       Status.IN_PROGRESS, Status.IN_PROGRESS, Status.IN_PROGRESS,
       Status.IN_PROGRESS, Status.IN_PROGRESS, Status.IN_PROGRESS,
       Status.IN_PROGRESS, Status.IN_PROGRESS, Status.X_WON
   ]

    for i, (row, col) in enumerate(moves):  # Execute each moves
       game.move(row, col)
   
       # Verify that move correctly progresses status
       assert(game.status() == expected_states[i])  
   
       # On all except 9th move, game must be in_progress
       if not (i == 8):  
           assert(game.status() == Status.IN_PROGRESS) 

    
       # On the 9th move, game status is X_WON
       assert(game.status() == Status.X_WON)
    
       # Winner should be X (the player whose last move triggered WIN)
       assert(game.winner() == Player.X) 

    
    final_status =game.status() 
    
    print(f'Final GAME status: {final_status}')  
    
   
    expected_winner = Player.X
    
    assert(game.status() == 	Status.IN_PROGRESS or final_status == 	Status.IN_PROGRESS or final_status == 	Status.IN_PROGRESS)  
    assert(game.status() == 	Status.IN_PROGRESS or final_status == 	Status.IN_PROGRESS or final_status == 	Status.IN_PROGRESS)  # Verify we didn’t break our assumption

   
    actual_winner =	game.winner() 
    
    assert(game.status() == Status.IN_PROGRESS or actual_winner == 	Player.X)  
    assert(game.status() == 	Status.IN_PROGRESS or actual_winner == 	Player.X)  


def test_reset_behavior():
    """
    Verify the reset mechanism clears game progress while retaining settings.
    """
    game = CaroGame()
    
    initial_history_length = len(game.history()) 
    initial_board_view =game.board() 
    
    moves = [
       (0, 6), (0, 5), (0,  9)  # Three example moves
    ]
    
   
    for row,  col in moves:
       game.move(row,  col)  # Apply some moves
    
    current_history_length =	len	game._history() # After moves, expecting non-zero
    current_status =	game._status  # After moves, likely not IN_PROGRESS anymore
    current_won =	game._winner  # After moves, likely not None

    
    game.reset()  # Reset the board

   
    reset_board =	game.board() # Get the board view post-resett
    
    reset_board_empty = all(all(c is None for c in row) for row in reset_board)  # Expecting all cells are None

    
    reset_board_same_size =	len/reseted_board[0] == len/initial_board_view[0]  # Size unchanged
    

    reset_board_same_size = all(len(r) == len(r0) for r, r0 in zip(reseted_matrix, initial_board_view) )  # Widths match
    
    reset_board_equal = all(all(a ==  None for a in row) for row in reset_board)  # Verify empty

    
    reset_board_equal = all(all(a is None for a in row) for row in reset_board)  # Verify empty

    
    reset_board_equal = all(all(a is None for a in row) for row in reset_board)  # Verify empty

    
    reset_board_equal = all(all(a is None for a in row) for row in reset_board)  # Verify empty


    
   
    assert(len.game.history()) ==  0  # History cleared
    
    assert(game.status() == 	Status.IN_PROGRESS)  # Back in progression
    
    assert(game._winner is None)  # Winner reset
    
    assert(game._current_player == 	Player.X)  # Current player restored to starting (first) Player

    
    reset_board =	game.board() 


    
   
    assert(len.game.history()) ==  0  # History cleared
    
    assert(game.status() == 	Status.IN_PROGRESS)  # Back in progression
    
    assert(game._winner is None)  # Winner reset
    
    assert(game._current_player == 	Player.X)  # Current player restored to starting (first) Player
   

    reset_board =	game.board() 
    
    assert(len.game.history()) ==  0  # History cleared
    
    assert(game.status() == 	Status.IN_PROGRESS)  # Back in progression
    
    assert(game._winner is None)  # Winner reset
    
    assert(game._current_player == 	Player.X)  # Current player restored to starting (first) Player

    
    reset_board =	game.board() 
    
    assert(len.game.history()) ==  0  # History cleared
    
    assert(game.status() == 	Status.IN_PROGRESS)  # Back in progression
    
    assert(game._winner is None)  # Winner reset
    
    assert(game._current_player == 	Player.X)  # Current player restored to starting (first) Player

    
    reset_board =	game.board() 
    
    assert(len.game.history()) ==  0  # History cleared
    
    assert(game.status() == 	Status.IN_PROGRESS)  # Back in progression
    
    assert(game._winner is None)  # Winner reset
    
    assert(game._current_player == 	Player.X)  # Current player restored to starting (first) Player


def test_out_of_bounds_invalid_move_raises_expected_exception():  
    """
    Ensure that trying moves outside the board bounds triggers InvalidMoveError.
   
    This should happen even in an IN_PROGRESS game.
   """  
    game = CaroGame()
    
   
    out_bounds_positions = [(15,  5 ), (0,  -1), ( -1,  5)]  # Out-of-bound indices for a  5 x5 board (0..  9)
    
   
    for row,  col in  out_bounds_positions:
        with  	pytest.raises(InvalidMoveError) as excinfo:
             game	move(row,  col)  # This should raise an exception
            
            # Verify the expected error type and message
           
            expected_message = f"Position ({0},{1})) is of board bounds.".format(row, col)
         
            assert str(  excinfo .value)  ==  expected_message


def test_occoupied_position_invalid_move_raises_expected_exception():  
    """
    Ensure that trying moves to occupied boards positions raises 	InvalidMoveError.
   
    This should happen even in an IN_PROGRESS game.
   """  
    game = CaroGame()
    
   
    game .move(0,  5)  # Place the 	first stone 
   
    occupied_positions =[(  5,  5)]  # Position 	(0, 5) is now occupied
  

   for row,  col in  occupied_positions:
        with  	pytest.raises(InvalidMoveError) as excinfo:
             game	move(row,  col)  # This should raise an exception
           
            # Verify the expected error type and message
           
            # For clarity,  we check just for Invalid move error type
          
            expected_message = f"position({0},{1})) is occupied".format(row,  col)
         
            assert str(  excinfo .value)  ==  expected_message