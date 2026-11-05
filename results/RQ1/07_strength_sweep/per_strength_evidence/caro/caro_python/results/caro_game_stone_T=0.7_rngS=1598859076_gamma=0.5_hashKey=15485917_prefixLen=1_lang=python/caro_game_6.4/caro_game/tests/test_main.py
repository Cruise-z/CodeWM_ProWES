""" Automated tests for the Caro game runtime and core behavior.

These tests validate:
- Runtime wiring: Main.py imports and executes correctly
- Canonical nine-move horizontal win: No win before ninth, immediate win on ninth
- Validation precedence: GameOverError before other checks
- Reset behavior: Clean slate restoration
- Error handling: InvalidMoveError for out-of-bounds/occupied during IN_PROGRESS
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test runtime wiring and canonical nine-move horizontal X win."""
    # Execute the demo
    final_game = run_demo()
    
    # Validate the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Win condition (5 in a row horizontally)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in progress
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Ensure game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds():
    """Test InvalidMoveError for out-of-bounds moves."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Ensure game remains in progress and untouched
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied():
    """Test InvalidMoveError for moves on occupied cells."""  
    game = CaroGame(size=15, first_player=Player.X)
    
    # Occupy a cell
    game.move(7, 3)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)
        
    # Ensure game remains in progress and untouched
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_win_sequence():
    """Test the exact canonical nine-move sequence leading to horizontal X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play exactly nine moves
    expected_positions = [
        (7, 3),  # First move by X
        (7, 4),  # Second move by O
        (7, 5),  # Third move by X
        (7, 6),  # Fourth move by O
        (7, 7),  # Fifth move by X
        (7, 8),  # Sixth move by O
        (7, 9),  # Seventh move by X
        (7, 10), # Eighth move by O
        (7, 11), # Ninth move by X - Win condition
    ]
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Play through nine moves
    for idx, (r, c) in enumerate(expected_positions):
        current_player = Player.X if idx % 2 == 0 else Player.O
        assert game.current_player() == current_player
        
        if idx < 8:  # First 8 should be valid and not result in a win
            assert game.status() == Status.IN_PROGRESS
        else:  # 9th move (index 8) should win for X
            assert game.status() == Status.X_WON
            
        game.move(r, c)
        
        # Validate the history
        assert len(game.history()) == idx + 1
        latest_move = game.history()[idx]
        assert latest_move.row == r
        assert latest_move.col == c
        assert latest_move.player == current_player
        
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    original_board_size = game.board().__len__() # Should equal 15
    original_history_length = 0
    original_player = Player.X
    original_winner = None
    original_status = Status.IN_PROGRESS


    assert len(game.history()) == original_history_length
    assert len(game.board()) == original_board_size
    assert all(all(cell is None for cell in row) for row in game.board())
    assert game.status() == original_status
    assert game.current_player() == original_player
    assert game.winner() == original_winner


    # Play a couple moves
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O
    game.move(7, 5)  # Player X
    
    assert len(game.history()) == 3
    assert all(all(cell is None for cell in row) for row in game.board())


    game.reset()
    assert len(game.history()) == 0
    assert len(game.board()) == original_board_size
    assert all(all(cell is None for cell in row) for row in game.board())
    assert game.status() == original_status
    assert game.current_player() == original_player
    assert game.winner() == original_winner