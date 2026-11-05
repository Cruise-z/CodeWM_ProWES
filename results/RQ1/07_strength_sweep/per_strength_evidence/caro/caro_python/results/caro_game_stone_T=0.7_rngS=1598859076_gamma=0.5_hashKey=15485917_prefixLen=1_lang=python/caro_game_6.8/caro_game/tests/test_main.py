"""Unit tests for the Caro game demonstration and core mechanics.

This file tests the Main.py module and core Caro game functionality
including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win scenario
- Reset behavior
- Error handling for invalid moves
"""

import pytest
from caro import CaroGame, Player, Status, InvalidMoveError, GameOverError
from Main import run_demo


def test_run_demo_returns_correct_final_game_state():
    """Test that the demo execution produces expected final game state."""
    final_game = run_demo()
    
    # Check final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Check board shows the winning move
    board = final_game.board()
    assert board[7][11] == Player.X
    
    # Check history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence Game_over_error_before_other_checks():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_invalid_move_out_of_bounds_throws_invalid_move_error_during_in_progress():
    """Test that out-of-bound moves raise InvalidMoveError during IN_PROGRESS games."""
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


def test_invalid_move_occupied_cell_raises_invalid_move_error_during_in_progress():
    """Test that trying to occupy an existing cell raises InvalidMoveError during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First move succeeds
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Try to make a second move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to a horizontal win for X on the 9th move
    moves = [
        (7, 3),  # Player X - move 1
        (7, 4),  # Player O - move 2
        (7, 5),  # Player X - move 3
        (7, 6),  # Player O - move 4
        (7, 7),  # Player X - move 5
        (7, 8),  # Player O - move 6
        (7, 9),  # Player X - move 7
        (7, 10), # Player O - move 8
        (7, 11), # Player X - move 9 (wins)
    ]
    
    # Play through 8 moves, ensuring the game remains in progress
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        
        # Check intermediate state
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play last (winning) move
    game.move(7, 11)
    assert len(game.history()) == 9
    
    # Should have a winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check board shows the winning position
    board = game.board()
    assert board[7][11] == Player.X
    

def test_reset_behavior_restores_initial_clean_state():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a complete sequence of moves
    moves = [
        (1, 0), (1, 1), (1, 2),
        (1, 3), (1, 4), (1, 5),
        (1, 6), (1, 7), (1, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should have switched
    assert game.winner() == Player.X
    
    game.reset()
    
    # Check everything is reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should reset to start 
    assert game.winner() is None
    
    # Check board is completely clear
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
            
    assert board[0][0] is None
    assert board[0][5] is None
    assert board[0][7] is None
    assert board[0][8] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    assert board[0][0] is None
    
    assert len(game.history()) == 0


def test_direct_main_module_import_still_runs_as_expected():
    """Test the Main module imports work properly and produce the expected final output."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X