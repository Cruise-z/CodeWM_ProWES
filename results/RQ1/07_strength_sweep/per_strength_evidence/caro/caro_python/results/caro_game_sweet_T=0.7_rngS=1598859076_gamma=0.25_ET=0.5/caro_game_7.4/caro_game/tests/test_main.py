"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # GIVEN: A fresh game state from the demo
    game = run_demo()
    
    # THEN: The game should be in a terminal state (X_WON)
    assert game.status() == Status.X_WON
    
    # AND: The winner should be Player.X
    assert game.winner() == Player.X
    
    # AND: History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # AND: The last move should be (7, 11) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that validation errors are raised in correct precedence."""
    # GIVEN: A new game state
    game = CaroGame()
    
    # WHEN: Trying to make a move out-of-bounds
    # THEN: Should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # WHEN: Trying to make a move on an occupied cell
    # GIVEN: A move executed previously    
    game.move(0, 0)
    
    # THEN: Should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # WHEN: Trying to make a move after game over
    # GIVEN: A winning game state for O
    game2 = CaroGame()
    winning_moves = [(0, 0), (1, 0), (2, 0), (3, 0), (4, 0)]
    for row, col in winning_moves:
        game2.move(row, col)
            
    # THEN: Should raise GameOverError
    with pytest.raises(GameOverError):
        game2.move(5, 0)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence creates a horizontal win only on the ninth move."""
    # GIVEN: A fresh game state
    game = CaroGame()
    
    # BEFORE: No win should occur on early moves
    horizontal_moves = [
        (7, 3),   # X
        (7, 4),   # O
        (7, 5),   # X
        (7, 6),   # O
        (7, 7),   # X
        (7, 8),   # O
        (7, 9),   # X
        (7, 10),  # O
    ]
    
    # Play through to 8 moves, should be in progress
    for row, col in horizontal_moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # ON: Exact 9th move, should result in win 
    game.move(7, 11)  # X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the reset method properly resets game state."""
    # GIVEN: A game state that has moved
    game = CaroGame()
    starting_moves = [(0, 0), (0, 1), (0, 2)]
    for row, col in starting_moves:
        game.move(row, col)
            
    # WHEN: Call reset method
    game.reset()
    
    # THEN: Board should be empty (no players)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
               
    # AND: History should be reset   
    assert game.history() == []
    
    # AND: Winner should be reset   
    assert game.winner() is None
    
    # AND: Status should be reset   
    assert game.status() == Status.IN_PROGRESS
    
    # AND: Current player should be reset to first player
    assert game.current_player() == Player.X


def test_board_size_default():
    """Test that the board defaults to 15x15 dimensions."""
    # GIVEN: A fresh game state with default construction
    game = CaroGame()
    
    # THEN: Ensure internal board is of correct size
    expected_size = 15
    expected_grid = [[None] * expected_size for _ in range(expected_size)]
    actual_grid = game.board()
    assert len(actual_grid) == expected_size
    assert len(actual_grid[0]) == expected_size
    assert actual_grid == expected_grid

    
def test_different_first_player():
    """Test game construction with different first player."""
    # GIVEN: A game starting with Player.O
    game = CaroGame(first_player=Player.O)
    
    # THEN: Ensure current player reflects this
    assert game.current_player() == Player.O
    
    # GIVEN: A subsequent win with different first player sequence 
    winning_moves_other_start = [(0, 0), (1, 0), (2, 0), (3, 0), (4, 0)]
    game2 = CaroGame(first_player=Player.O)
    for row, col in winning_moves_other_start:
        game2.move(row, col)
            
    # THEN: game2 should be in progress for O's turn
    assert game2.status() == Status.IN_PROGRESS
    
    # Make one more move to cause an O win 
    game2.move(5, 0) 
    assert game2.status() == Status.O_WON


def test_instantiate_move_objects():
    """Test move creation at the edge of what's supposed to stay functional."""
    # GIVEN: A move from the history  
    expected_move = Move(0, 1, Player.X)
    
    # THEN: It's properly instantiated  
    assert expected_move.row == 0
    assert expected_move.col == 1
    assert expected_move.player == Player.X


def test_enum_representations():
    """Basic verification that the required enum imports behave."""
    # GIVEN: Player and Status enum imports from the caro package
   
    # THEN: Enum equality checks hold
    assert Player.X == Player.X
    assert Player.O != Player.X    
    assert Status.IN_PROGRESS != Status.X_WON


def test_make_one_invalid_move_and_check_state_stored_same():
    """Verifying InvalidMoveError is correctly handled without changing anything."""
    # GIVEN: A new state for the game 
    game = CaroGame()
    
    # Capture pre-moves history  
    starting_history = game.history()
    
    # Capture pre-moves current player state   
    starting_player = game.current_player()
    
    # Capture pre-moves status
    starting_status = game.status()
    
    # Capture pre-moves board state for later
    starting_board = game.board()
    
    # WHEN: Trying to make one (out bounds) invalid move
    
    try:
        game.move(-1, 0) 
    except InvalidMoveError:
        pass 
        
    # THEN: No changes happened at all
        
    # Check history is unmutated
    assert game.history() == starting_history
    
    # Check player hasn't changed
    assert game.current_player() == starting_player
    
    # Check status hasn't changed
    assert game.status() == starting_status
   
    # Check board is unmutated
    assert game.board() == starting_board

    
def test_make_one_gameover_move_and_check_state_stored_same():
    """Verifying GameOverError is correctly handled without changing anything."""
    # GIVEN: A new state for the game 
    game = CaroGame()
    
    # Capture pre-moves history  
    starting_history = game.history()
    
    # Capture pre-moves current player state   
    starting_player = game.current_player()
    
    # Capture pre-moves status
    starting_status = game.status()
    
    # Capture pre-moves board state for later
    starting_board = game.board()
    
    # Make enough moves until win 
    winning_moves = [(0, 0), (1, 0), (2, 0), (3, 0), (4, 0)]
    for row, col in winning_moves:
        game.move(row, col)
            
    # Check that the game state has moved into X WIN  
    assert game.status() == Status.X_WON  
    
    # Capture a new state that is in win 
    winning_history = game.history()
    
    # Capture a new state that is in win 
    winning_current_player = game.current_player()
    
    # Capture a new state that is in win 
    winning_status = game.status() 
    
    # Capture a new state that is in win 
    winning_board = game.board()
    
    # WHEN: Trying to make one (out bounds) invalid move
    
    try:
        game.move(0, 1) 
    except GameOverError:
        pass 
        
    # THEN: No changes happened at all
        
    # Check history is unmutated
    assert game.history() == winning_history
    
    # Check player hasn't changed
    assert game.current_player() == winning_current_player
    
    # Check status hasn't changed
    assert game.status() == winning_status
   
    # Check board is unmutated
    assert game.board() == winning_board

    
def test_ensure_moves_are_tracked():
    """Verifying move records are retained accurately throughout the game.""" 

    # GIVEN: A new state for the game 
    game = CaroGame()
    
    # Make two legal moves  
    game.move(0, 0) 
    game.move(0, 1)
  
    # Check that these are both tracked in the history  
    expected_history = [
        Move(0, 0, Player.X),
        Move(0, 1, Player.O)
    ]

   actual_history = game.history()    
    assert len(actual_history) == 2
    assert actual_history[0].row == expected_history[0].row
    assert actual_history[0].col == expected_history[0].col  
    assert actual_history[0].player == expected_history[0].player    
    assert actual_history[1].row == expected_history[1].row
    assert actual_history[1].col == expected_history[1].col  
    assert actual_history[1].player == expected_history[1].player  

    # Make two more   
    game.move(0, 2)
    game.move(0, 3)
    
    # Check that the history reflects this
    expected_history_extended = [
        Move(0, 0, Player.X),
        Move(0, 1, Player.O),
        Move(0, 2, Player.X),
        Move(0, 3, Player.O)
    ]

    actual_history_extended = game.history()    
    assert len(actual_history_extended) == 4
    
    for i, expected_item in enumerate(expected_history_extended):
        assert actual_history_extended[i].row == expected_item.row
        assert actual_history_extended[i].col == expected_item.col  
        assert actual_history_extended[i].player == expected_item.player    
        
    

## end of test block - do not manually edit below this line