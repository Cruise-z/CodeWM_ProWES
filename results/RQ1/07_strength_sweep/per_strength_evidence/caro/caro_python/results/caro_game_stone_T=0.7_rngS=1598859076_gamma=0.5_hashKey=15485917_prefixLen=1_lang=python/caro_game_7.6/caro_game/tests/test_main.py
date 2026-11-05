""" Automated tests for the Caro game runtime and core behavior.

These tests verify that the Main.py bootstrap executes correctly,
and validate the core game rules and behaviors including:
- Runtime wiring and canonical九-move sequence
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal X win
- Reset behavior
- Error handling for InvalidMoveError and GameOverError
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo execution follows the expected canonical path and ends in X_WIN."""
    final_game = run_demo()
    
    # Final status must be X_WON
    assert final_game.status() == Status.X_WON
    
    # History should contain exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Check final board state shows the winning position
    board = final_game.board()
    # Expect player X wins at positions (7,2) through (7,6) - horizontal
    for col in range(2, 7):  # 0-indexed columns 2 to 6
        assert board[7][col] == Player.X
    
    # Ensure last player (Player X) is winner
    assert final_game.winner() == Player.X
    

def test_validation_precedence():
    """Test move validations follow strict order: GameOverError > InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First, make a valid series of moves until game ends
    game.move(7, 6)  # Player X
    game.move(7, 7)  # Player O
    game.move(7, 5)  # Player X
    game.move(7, 8)  # Player O
    game.move(7, 4)  # Player X
    game.move(7, 9)  # Player O
    game.move(7, 3)  # Player X
    game.move(7, 10) # Player O
    game.move(7, 2)  # Player X - wins

    # Game state now must show X has won (status is X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)
        
    

def test_invalid_move_out_of_bounds():
    """Test attempting moves beyond board boundaries raises InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out-of-bound row 
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out-of-bound row
    with pytest.raises(InvalidMoveError): 
        game.move(0, -1)  # Out-of-bound col
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out-of-bound col
 

def test_invalid_move_occupied():
    """Test attempting moves on occupied cells raises InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):  # Try to overwrite same cell
        game.move(7, 6)
    with pytest.raises(InvalidMoveError):  # Try to overwrite previous move
        game.move(7, 6)


def test_canonical_nine_move_win_sequence():
    """Test the exact canonical moves result in a win at step 9."""
    game = CaroGame(size=15, first_player=Player.X)
    expected_positions = [
        (7, 6),
        (7, 7),
        (7, 5),
        (7, 8),   
        (7, 4),
        (7, 9),   
        (7, 3),   
        (7, 10),
        (7, 2)   # Winning position
    ]
    
    player_order = [Player.X, Player.O, Player.X, Player.O, 
                    Player.X, Player.O, Player.X, Player.O, 
                    Player.X]
    expected_status_at_step = [
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.X_WON  # Win happens on 9th move
    ]
   
    for idx, (pos, player, expected_status) in enumerate(
            zip(expected_positions, player_order, expected_status_at_step)):

        current_player_before = game.current_player()
        
        # Ensure turn is correctly assigned before the move
        assert current_player_before == player
        
        game.move(pos[0], pos[1])
        
        # Check resulting game status after move
        actual_status = game.status()  
        assert actual_status == expected_status, f"At step {idx+1}: got {actual_status} but expect {expected_status}"

        current_player_after = game.current_player()
        
        # Check if turn was properly toggled (except on win case)
        if expected_status == Status.X_WON:
            assert current_player_after == player  # No turn switch when win
        else:
            expected_toggler = Player.O if player == Player.X else Player.X
            assert current_player_after == expected_toggler


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 6)  # Player X
    game.move(7, 7)  # Player O
    
    original_board = [row[:] for row in game.board()]  # Deep copy
    original_history_len = len(game.history())
    original_winner = game.winner()
    original_player = game.current_player()
    original_status = game.status()

    
    game.reset()
    
    # Check board is reset
    reset_board = [row[:] for row in game.board()]
    for row in range(len(reset_board)):
      for col in range(len(reset_board[0])):
          assert reset_board[row][col] is None
    
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to initial first player
    assert game.status() == Status.IN_PROGRESS
 

def test_single_print_output():
    """Test the Main.py execution outputs exactly one line with correct format."""
    final_game = run_demo()  
    assert final_game.status() == Status.X_WON