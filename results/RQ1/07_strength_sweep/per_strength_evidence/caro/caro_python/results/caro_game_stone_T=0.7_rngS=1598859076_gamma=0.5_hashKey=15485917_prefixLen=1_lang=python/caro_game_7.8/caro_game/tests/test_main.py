""" Automated tests for the Caro game runtime and core behavior.

These tests validate the protocol-compliant implementation including:
- Basic runtime wiring
- Canonical nine-move horizontal win scenario
- Validation precedence (GameOverError before other checks)
- Reset behavior
- Error handling for InvalidMoveError conditions
"""

import pytest
from caro import CaroGame, Player, Status, InvalidMoveError, GameOverError
from Main import main


def test_runtime_wiring_and_canonical_win():
    """Test runtime bootstrapping and canonical nine-move horizontal X win."""
    # Execute the demo directly
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence (9 moves)
    # Horizontal winning sequence: rows 7, columns 0-4
    canonical_sequence = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X - wins!
    ]
    
    # Play the exact canonical moves
    for row, col in canonical_sequence:
        game.move(row, col)
        
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    canonical_sequence = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X - wins!
    ]
    
    # Execute canonical moves until game ends
    for row, col in canonical_sequence:
        game.move(row, col)
        
    # Game should now be in a terminal status
    assert game.status() != Status.IN_PROGRESS
    assert game.status() == Status.X_WON
    
    # Attempt to make another move - this must raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
        
    # Game state unchanged
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Out-of-bound moves also raise InvalidMoveError on completed games
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board bounds


def test_invalid_move_out_of_bounds():
    """Test move raises InvalidMoveError for out-of-bound coordinates."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
          
    with pytest.raises(InvalidMoveError) as exception:
        game.move(-1, 0)  # Invalid row index
          
    assert len(game.history()) == 0  # History not changed
    assert game.status() == Status.IN_PROGRESS  # Status not changed


def test_invalid_move_occupied_cell():
    """Test move raises InvalidMoveError for occupied cell."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 0)  # Valid first move
    
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
          
    with pytest.raises(InvalidMoveError) as exception:
        game.move(7, 0)  # Try to occupy same cell
          
    assert len(game.history()) == 1  # History not changed
    assert game.status() == Status.IN_PROGRESS  # Status not changed


def test_canonical_win_on_ninth_move():
    """Test win condition triggers only on the ninth move in the horizontal sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
          
    move_sequence = [
       (7, 0),  # Player X - no win  
       (7, 1),  # Player O - no win
       (7, 2),  # Player X - no win
       (7, 3),  # Player O - no win
       (7, 4),  # Player X - no win
       (7, 5),  # Player O - no win
       (7, 6),  # Player X - no win
       (7, 7),  # Player O - no win
       (7, 8),  # Player X - wins!
    ]
     
    assert len(game.history()) == 0
          
    expected_status_before_nine = [
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
    ]
     
    for idx, (r, c) in enumerate(move_sequence[:-1]):  # Skip last (9th) move
        current_move = (r, c)
        
        expected_status = expected_status_before_nine[idx]
        
        old_status = game.status()  
        old_hist_len = len(game.history())
        
        old_board_state = [row[:] for row in game.board()]
          
        game.move(r, c)
        
        current_game_status = game.status()  
        current_history_length = len(game.history())
        
        # Ensure status hasn't been affected yet
        assert current_game_status == Status.IN_PROGRESS
        assert current_history_length == old_hist_len + 1
          
    assert len(game.history()) == 8  
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 8)  # Now win should be achieved
          
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    canonical_sequence = [
       (7, 0),  # Player X
       (7, 1),  # Player O
       (7, 2),  # Player X
       (7, 3),  # Player O
       (7, 4),  # Player X
       (7, 5),  # Player O
       (7, 6),  # Player X
       (7, 7),  # Player O
       (7, 8),  # Player X - wins!
    ]
     
    assert len(game.history()) == 0
          
    # Play through some sequence
    for row, col in canonical_sequence:
       game.move(row, col)
        
     assert len(game.history()) == 9
          
    game.reset()
          
    assert len(game.history()) == 0
          
    assert game.status() == Status.IN_PROGRESS
          
    assert len(game.history()) == 0
          
    # Should have same board setup as start
    board_after_reset = [[None for _ in range(15)] for _ in range(15)]
          
    assert board_after_reset == game.board()
          
    # Current player restored
    assert game.current_player() == Player.X
          
    assert len(game.history()) == 0