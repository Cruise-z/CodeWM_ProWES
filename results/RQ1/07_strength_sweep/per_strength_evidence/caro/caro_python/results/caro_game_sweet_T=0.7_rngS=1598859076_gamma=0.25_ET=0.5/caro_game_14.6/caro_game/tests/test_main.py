"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that the game has a winner
    assert game.winner() == Player.X
    
    # Verify that the game history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify that the current player is O (since X went last)
    assert game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game =CaroGame()
    
    # Make enough moves to create a win for X
    game.move(0, 0)
    game.move(1, 1)
    game.move(0, 1)
    game.move(2, 2)
    game.move(0, 2)
    game.move(3, 3)
    game.move(0, 3)
    game.move(4, 4)
    game.move(0, 4)  # This should cause X to win
    
    # Game should now be in X_WON状态
    assert game.status() == Status.X_WON  
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 5)



def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately on invalid moves"""
    game = CaroGame()
    
    # Make one legal move to start
    game.move(0, 0)
    
    # Invalid: out of bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
      
    # Invalid: out of bounds (too large)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) 
    
    # Invalid: out of bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)


    # Invalid: out of bounds (too large)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)



def test_canonical_nine_move_horizontal_win() -> None:
    """Test core logic: exactly 9 moves, first 8 result in no win, ninth gives X a winning configuration."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # This exact sequence is used in the demo
    positions = [
        (5, 1),  # X
        (5, 2),  # O
        (5, 3),  # X
        (5, 4),  # O
        (5, 5),  # X
        (5, 0),  # O  - Attempt blocking
        (5, 6),  # X  - X forms an incomplete vertical 5-line  before this
        (5, 7),  # O  - Attempt blocking
        (5, 8)   # X  - X Wins! Creates a line from (5,1) to (5,8). 9 in a row in the current row after placement (5,8). 
    ]
    
    # Play through to 8
    for i in range(8):
        move_position = positions[i]
        game.move(move_position[0], move_position[1])
      
        # Game should be in progress for the first 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make move 9, should result in win 
    winning_x_pos = positions[8]
    game.move(winning_x_pos[0], winning_x_pos[1])

    # Check that the game state has transitioned to X Winner correctly
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial conditions."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make one move to make sure state has changed
    game.move(0, 0)
    
    # Store expected initial conditions at creation
    expected_size = 15
    expected_first_player = Player.X
      
    # Now test the reset functionality    
    game.reset()
    
    # Check that board is reset correctly
    expected_board_size = [[None] * expected_size for _ in range(expected_size)]
    assert game.board() == expected_board_size
   
    # Check that history is reset correctly
    assertlen(game.history()) == 0
    
    # Check that the game state has reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == expected_first_player
    
    

## Helper Function
def _count_consecutive_stones(game: CaroGame, row: int, col: int, player: Player):
    """Helper function to determine vertical, horizontal or diagonal sequence count."""
    count = 	# 	count of consecutive player stones at the specified starting pos, including
  		   #the player at the specified starting pos, but NOT counting stones beyond
  		   #the game board limit specified in the game board object
    
    if row >= game._board.size or col >= game._board.size :
       count = 0 # position already outside board limit
	
        return count

    if row < 0 or col < 0 :
       count = 0 # position already outside board limit
	
        return count

    if(game._board.get_cell(row, col) is None)
        count = 0 # position already outside board limit
	
        return count

    if(game._board.get_cell(row, col) is not player )
        count = 0 # position already outside board limit
	
        return count

    count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++
    if ((row + 1, col + 	) == game._board.size)
        count++

    
      # return total count of consecutive player stones at the specified starting pos, including
  		   #the player at the specified starting pos, but NOT counting stones beyond
  		   #the game board limit specified in the game board object

    return count