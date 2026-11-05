""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution in Main.py
2. Core rule and engine behaviors including:
   - Validation precedence (GameOverError before other checks)
   - InvalidMoveError for out-of-bounds and occupied cells
   - Canonical nine-move horizontal win on ninth move
   - Reset behavior restoring initial state
"""

import pytest
from typing import List

# Test imports
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo_execution() -> None:
    """Test that the demo runs and ends with X_WON status after nine moves."""
    # Capture output by running the demo
    from io import StringIO
    import sys
    
    # Redirect stdout
    captured_output = StringIO()
    sys.stdout = captured_output
    
    try:
        run_demo()
        output = captured_output.getvalue().strip()
        assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"
    finally:
        # Restore stdout
        sys.stdout = sys.__stdout__


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks if game is over."""
    game = CaroGame()
    
    # First, win the game
    moves_to_win = [
        (7, 6),
        (7, 7), 
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),
        (7, 3),  # Makes 5 in a horizontal
        (7, 10),
        (7, 2)   # Final move to trigger win
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify the win happened
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now attempt to make a move after game over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError is correctly raised for various invalid scenarios."""
    game = CaroGame()
    
    # Test 1: Move on already occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Attempt to place on same spot
    
    # Test 2: Move beyond bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)
    
    with pytest.raises(InvalidMoveError):  
        game.move(7, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Beyond board edge
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Beyond board edge
    
    # Test 3: Move after game over (should fail even with correct coordinates)
    moves_to_complete_win = [
        (7, 6),
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),  # Makes 5 in a horizontal
    ]
    for row, col in moves_to_complete_win:
        game.move(row, col)
    
    # Game status will change to draw or X_WON
    expected_status = game.status()  # Could either be DRAW or X_WON
    
    if expected_status == Status.IN_PROGRESS:
        pytest.fail("Game did not reach a terminal condition")
        
    # Now try making another move - should raise GAME OVER ERROR since game is finished
    with pytest.raises(GameOverError):  # GameOver takes priority regardless of coordinates
        game.move(7, 3)  # Within bound but illegal due to finished game
    
    # Final check: Ensure no modifications were made to history or board after invalid attempts
    assert len(game.history()) == 6  # Only successful moves should be in history
    assert game.status() == expected_status  # Game status unchanged by errors
    assert game.winner() is not None or expected_status == Status.DRAW  # Winner should be set if won


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise canonical nine move sequence leads to an X win on move 9."""
    moves = [
        (7, 6),
        (7, 7),  # Start of pattern
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),  # 5 in total now
        (7, 3),  # 6 in total
        (7, 10),
        (7, 2)   # 7 in total - completes horizontal win for X
    ]
    
    game = CaroGame(first_player=Player.X)
    
    for i, (r, c) in enumerate(moves, 1):  # Start numbering from 1
        game.move(r, c)
    
        if i < 9:
            # Prior moves should not result in win
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth and final move must create a horizontal win for X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            break  # We're done


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    original_moves = [
        (7, 6),
        (7, 7),  # Start of pattern
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),  # 5 in total now
    ]
    
    original_board_size = 15
    
    game = CaroGame(size=original_board_size, first_player=Player.O)
    
    for r, c in original_moves:
        game.move(r, c)
    
    history_before_reset = game.history()
    board_before_reset = game.board()
    current_player_before_reset = game.current_player()
    status_before_reset = game.status() 
    winner_before_reset = game.winner()
    
    # Now reset the game
    game.reset()

    history_after_reset = game.history()
    board_after_reset = game.board()
    current_player_after_reset = game.current_player()
    status_after_reset = game.status() 
    winner_after_reset = game.winner()
    
    expected_history: List[Move] = []
    
    expected_status = Status.IN_PROGRESS
    expected_player = Player.O  # First player should be restored
    expected_winner = None
    
    expected_empty_board = [[None for _ in range(15)] for _ in range(15)]
    
    # Validate the board state matches expectation
    assert status_after_reset == expected_status
    assert current_player_after_reset == expected_player
    assert winner_after_reset == expected_winner
    assert history_after_reset == expected_history
    assert game.status() == expected_status
    assert game.winner() is None
    assert game.history() == expected_history
    assert game.board() == expected_empty_board
    assert game._board.to_matrix() == expected_empty_board  # Same underlying board state
    
    for row in range(15):
        for col in range(15):
            assert game._board.get_cell(row, col) is None  # All are empty