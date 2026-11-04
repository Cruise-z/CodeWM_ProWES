""" Automated tests for the Caro game main module and runtime behavior.

These tests validate the core functionality of the Caro game implementation
including runtime wiring, validation precedence, canonical nine-move win behavior,
and reset functionality. Tests are deterministic and headless.
"""

import sys
from typing import List

# Import test targets
import Main
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring() -> None:
    """Test that the demo runtime executes correctly and produces expected final state."""
    # Capture output by replacing stdout temporarily (since Main.py has a single print)
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        result = Main.run_demo()
    output = f.getvalue().strip()

    # Verify that the function returns successfully (it does not return anything meaningful)
    assert result is None
    
    # Verify that a single output line is printed with correct format
    assert output == "Status: X_WON"


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks if the game is over."""
    game = caro.CaroGame(first_player=Player.X)

    # First make some moves to get into progress status
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X - Win!
    # Game status should be X_WON after this last move
    
    # Now try playing another move after game is won, expect GameOverError 
    try:
        game.move(7, 12)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass # Expected behavior

    # Verify that the board and status didn't change due to previous bad move attempt
    board = game.board()
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Verify that no additional state change occurred from the invalid move attempt
    expected_history_positions = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)]
    actual_history_positions = [(m.row, m.col) for m in game.history()]
    assert actual_history_positions == expected_history_positions


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for out-of-bound moves and occupied positions on an IN_PROGRESS game."""
    game = caro.CaroGame(first_player=Player.X)

    # Play a few initial valid moves to make sure the board starts at progress status
    game.move(7, 3)  
    game.move(7, 4)  
    expected_history_length = 2

    # Test Attempting to place on an occupied position (should fail with InvalidMoveError)
    try:
        game.move(7, 3)  
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    # Verify that the board and status didn't change due to previous bad move attempt
    board = game.board()
    history_size = len(game.history())
    assert history_size == expected_history_length
    assert game.status() == Status.IN_PROGRESS  # Still in progress

    # Test Attempting to place on an out of bound position (should fail with InvalidMoveError)
    try:
        game.move(7, -1)  
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    try:
        game.move(-1, 3)  
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    try:
        game.move(7, 30)  
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    try:
        game.move(30, 3)  
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass # Expected behavior

    # Verify that the board and status didn't change due to previous bad move attempt
    board = game.board()
    history_size = len(game.history())
    assert history_size == expected_history_length
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise nine move sequence leading to an instantaneous X win on ninth move."""
    game = caro.CaroGame(first_player=Player.X)

    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Win!
    ]

    for i, (row, col) in enumerate(moves[:-1]):  # All but final move for intermediate checks
        game.move(row, col)
        # After all non-winning earlier moves expect IN_PROGRESS
        if i == 7:
            # After eight moves (before 9th), should be in progress.
            # But 9th move is the win, not 8th.
            pass # Just checking the loop works correctly
        
        if i == 0:
             # After first move we're still in progress and X plays second
             pass

    # After the 8 moves (7 X and 7 O),
    # Next should be move 9 by X at 7,11 (which makes it a horizontal win)
    last_position = moves[-1]
    last_player_was_X_before_move = game.current_player()  # After O played at 7,9 it's X turn
    
    try:
        game.move(7, 11)

    except GameOverError:
        pass # Not possible, since game was in progress before last move
    
    # Now check final state
    expected_status = Status.X_WON
    expected_winner = Player.X
    
    actual_status = game.status() 
    actual_winner = game.winner()
    actual_history_length = len(game.history())
    actual_board_state = game.board()

    expected_history_length = 9
    expected_history_positions =[(7,3), (7,4), (7,5), (7,6),(7,7), (7,8),(7,9), (7,10),(7,11)]

    actual_history_positions = [(move.row,move.col) for move in game.history()] 

    assert game.status() == expected_status # Must be won by X
    assert game.winner() == expected_winner
    
    expected_last_cell_value = Player.X
    
    last_cell_value = actual_board_state[last_position[0]][last_position[1]] 
    assert last_cell_value == expected_last_cell_value
    
    assert len(actual_history_positions) == expected_history_length
    assert actual_history_positions == expected_history_positions

def test_reset_behavior() -> None:
    """Test the reset method correctly restores initial game setup state."""
    original_first_player = Player.O
    original_board_size = 15
    original_game = caro.CaroGame(size=original_board_size, first_player=original_first_player)

    moves = [
        (7, 3),  # Start with a few board changes
        (7, 4),  #
        (7, 5),  #
        (7, 6),
    ]

    for row, col in moves:
        original_game.move(row, col)

    history_before_reset_len = len(original_game.history())
    board_before_reset = [[cell for cell in row ] for row in original_game.board()]
    current_player_being = original_game.current_player()
    

    original_game.reset() # Reset
    
    history_after_reset_len = len(original_game.history())
    board_after_reset = [[cell for cell in row ] for row in original_game.board()]
    current_player_restored = original_game.current_player()
    board_size_after = original_game.board()

    expected_status = Status.IN_PROGRESS
    expected_history_length = 0
    expected_player_restored = Player.O
    expected_board_size = 15
    expected_player_cells_empty_after = None
    
    actual_status = original_game.status() 
    actual_history_length = history_after_reset_len
    actual_player_restored = current_player_restored 
    actual_board_size = len(board_after_reset) 
    
    actual_board_empty_rows_cols=[(i,j) for i in range(actual_board_size)
                                  for j in range(actual_board_size)
                                  if board_after_reset[i][j]==expected_player_cells_empty_after] 

    # After reset check all aspects:
    assert original_game.status() == expected_status
    
    assert history_after_reset_len== 0
    assert len(actual_board_empty_rows_cols) == expected_board_size * expected_board_size
    
    assert current_player_restored == expected_player_restored # From constructor args
    
    board_size_check_actual_size = actual_board_size
    expected_size_check =  expected_board_size
    assert (board_size_check_actual_size == expected_size_check) and \
              (board_size_check_actual_size > 0)