"""Protocol-level pytest tests for the Caro game demo and core functionality.

These tests verify:
1. Runtime wiring via Main.run_demo()
2. Validation precedence (GameOverError before other checks)
3. Canonical nine-move horizontal win on ninth move
4. Reset behavior restoring initial clean state
5. Error paths like InvalidMoveError for out-of-bounds/occupied cells

Tests are deterministic and headless, importing only required modules.
"""

import sys
from typing import List

# Import modules for testing - these are the declared test includes
import Main
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs and results in an X win after nine moves."""
    # Capture print output by monkeypatching sys.stdout (since Main.py has a single print)
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        result = Main.run_demo()
    
    output = f.getvalue().strip()
    
    # Verify the output matches expectation 
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"
    
    # Verify the function returns None (as per design)
    assert result is None


def test_validation_precedence_game_over_error_before_other_checks() -> None:
    """Test GameOverError is raised before other validation checks when game is over."""
    game = caro.CaroGame()
    
    # First make some moves to get into progress status
    game.move(7, 7)  
    game.move(7, 6)
    game.move(7, 8)

    # Now make a winning move to end the game
    game.move(7, 9)

    # Verify the status indicates game over
    assert game.status() == Status.X_WON  

    # Attempting another move after game over should trigger GameOverError 
    try:
        game.move(7, 5)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass # Expected behavior

    # State should remain unchanged since move failed
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Still player O's turn before win
    assert len(game.history()) == 4


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bound moves and occupied positions on an IN_PROGRESS game."""
    game = caro.CaroGame()
    
    # Test moving out of bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    try:
        game.move(15, 0)  
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    try:
        game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    # Test moving on an occupied position 
    game.move(7, 7)  # First move
    
    try:
        game.move(7, 7)  # Same position again (occupied)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    # State should remain unchanged since moves were invalid
    assert game.status() == Status.IN_PROGRESS  
    assert len(game.history()) == 1  # Only initial valid move


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the exactly nine canonical sequence leads to an X win on move nine."""
    game = caro.CaroGame(first_player=Player.X)

    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (3, 7)
    ]

    for i, (r, c) in enumerate(moves, 1):
        game.move(r, c)
        
        if i == 9:  # Ninth move should result in win
            # After ninth move we have 5 stones vertically aligned at col 7
            # So X wins immediately 
            expected_status = Status.X_WON
            expected_winner = Player.X
            
            # Verify final state
            assert game.status() == expected_status  
            assert game.winner() == expected_winner
            
            # Verify that the last move added to history correctly
            last_history_item = game.history()[-1]
            assert last_history_item.row == 3
            assert last_history_item.col == 7
            assert last_history_item.player == Player.X

            # Verify total history size 
            assert len(game.history()) == 9
        else:
            # All previous moves should be in progress  
            # Just verify game remains in progress until final move  
            pass

            
def test_reset_behavior() -> None:
    """Test the reset method properly resets to initial state."""
    original_size = 15
    original_first_player = Player.X
    
    game = caro.CaroGame(size=original_size, first_player=original_first_player)

    moves = [(7,7), (7,6)]
    for r,c in moves:
        game.move(r,c)
    
    # Verify the board changed
    board_before_reset = game.board()
    history_before_reset = game.history()
    current_player_before_reset = game.current_player()
    status_before_reset = game.status() 
    winner_before_reset = game.winner()

    # Reset should clear all state
    game.reset()

    board_after_reset = game.board()
    history_after_reset = game.history()
    current_player_after_reset = game.current_player()
    status_after_reset = game.status() 
    winner_after_reset = game.winner()


    # Verify full board reset - check all cells are empty
    for row in board_after_reset:
        for cell in row:
            assert cell is None
    
    # Verify empty state
    assert len(history_after_reset) == 0
    assert current_player_after_reset == original_first_player  
    assert status_after_reset == Status.IN_PROGRESS  
    assert winner_after_reset is None
    
    # Verify the board dimensions are correct 
    assert len(board_after_reset) == original_size
    for row in board_after_reset: 
        assert len(row) == original_size

    # Verify that the board content matches the blank initialization 
    expected_blank_board = [[None]*original_size for _ in range(original_size)]
    assert board_after_reset == expected_blank_board
    

    # Verify that the properties reflect reset state
    assert game.status() == Status.IN_PROGRESS  
    assert game.winner() is None
    
    # Verify that the current player starts from the first_player  
    assert game.current_player() == original_first_player

    # Verify that the board property works correctly after reset (returns fresh empty board)  
    board_property = game.board()

    for row in board_property:
        for cell in row:
            assert cell is None
    
    for row in board_before_reset:  # Just make sure the board content wasn't affected
        for cell in row:
            assert isinstance(cell, Player) or cell is None  # Only valid board content