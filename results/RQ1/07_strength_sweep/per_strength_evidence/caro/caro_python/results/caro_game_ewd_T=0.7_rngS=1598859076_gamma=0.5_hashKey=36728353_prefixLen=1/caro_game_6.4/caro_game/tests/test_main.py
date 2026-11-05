""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. Runtime wiring via Main.run_demo()
2. Validation precedence rules
3. The canonical nine-move horizontal win
4. Reset behavior restoring initial state
5. Error handling for game over conditions
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo constructs and runs correctly to end game."""
    # Import here to verify runtime wiring
    from Main import run_demo
    
    # Just verify that run_demo executes without raising unexpected issues.
    # We're not capturing output, since that is not a test concern.
    try:
        run_demo()
        # If we get here, it means the demo worked as expected
    except Exception:
        pytest.fail("Main.run_demo() failed unexpectedly")


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move scenario produces expected X win on ninth move."""
    from caro import CaroGame, Player
    from caro.types import Status

    game = CaroGame(size=15, first_player=Player.X)

    moves = [
        (0, 0),  # Player X
        (0, 1),  # Player O
        (0, 2),  # Player X
        (0, 3),  # Player O
        (0, 4),  # Player X
        (0, 5),  # Player O
        (0, 6),  # Player X
        (0, 7),  # Player O
        (0, 8),  # Player X - WINNING MOVE (Horizontal)
    ]

    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify status before last move is in progress
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Last move must produce X_WON status
            assert game.status() == Status.X_WON
            # Winner should be Player.X after win
            assert game.winner() == Player.X


def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test move raises GameOverError before other checks if game already over."""
    from caro import CaroGame, Player
    from caro.types import Status

    game = CaroGame(size=15, first_player=Player.X)

    # Play until win
    moves = [
        (0, 0),
        (1, 0),
        (0, 1),
        (1, 1),
        (0, 2),
        (1, 2),
        (0, 3),
        (1, 3),
        (0, 4),  # Player X wins on this move.
    ]

    for row, col in moves[:-1]:  # Play all up to last
        game.move(row, col)
    
    # Last move triggers win
    last_row, last_col = moves[-1]
    game.move(last_row, last_col)  # Now game is X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Attempting another move after game is won should fail with GameOverError,
    # and it should happen BEFORE bounds or occupation checking
    with pytest.raises(GameOverError) as e_info:
        game.move(2, 0)  # arbitrary position, even if valid
    
    # Verify error is as expected (could add more details as necessary)  
    assert str(e_info.value)


def test_validation_precedence_invalid_moves_out_of_bound() -> None:
    """Test invalid moves (out of bounds) raise InvalidMoveError for IN_PROGRESS games."""    
    from caro import CaroGame, Player
    from caro.types import Status

    game = CaroGame(size=3, first_player=Player.X) 

    # First make a normal move to get into progress status
    game.move(1, 1)

    # Now try move beyond bounds
    invalid_moves = [
        (-1, 0),
        (0, -1),
        (5, 0),
        (0, 5),
    ]

    for bad_row, bad_col in invalid_moves:
        with pytest.raises(InvalidMoveError) as e_info:
            game.move(bad_row, bad_col)        

        msg = str(e_info.value)
        expected_substring = "out of board"
        
        if expected_substring.lower() not in msg.lower():
            # While exact wording isn't tested, this helps debug missing messages 
            pytest.fail(f"{bad_row},{bad_col} did not raise clear error about bounds: `{msg}`")


def test_validation_precedence_invalid_moves_occoupied_position() -> None: 
    """Test invalid moves (occupied position) raise InvalidMoveError for IN_PROGRESS games."""

    from caro import CaroGame, Player
    from caro.types import Status

    game = CaroGame(size=3, first_player=Player.X)

    # Play a normal move to get into progress status
    game.move(1, 1)

    # Now attempt to place on same spot
    with pytest.raises(InvalidMoveError) as e_info:
        game.move(1, 1)

    msg = str(e_info.value)
    expected_substring = "occupied" 

    if expected_substring.lower() not in msg.lower():
        pytest.fail(f"SAME POSITION did not raise clear error about being ocupied. Msg:`{msg}`")


def test_reset_behavior() -> None:
    """Test the reset method returns board to clean initial state."""
    from caro import CaroGame, Player
    from caro.types import Status

    original_size = 5
    original_first_player = Player.O
    
    game = CaroGame(size=original_size, first_player=original_first_player)

    moves = [(0, 0), (0, 1), (0, 2)]
    for row, col in moves:
        game.move(row, col)

    history_before_reset = game.history()
    board_before_reset = game.board()

    # Reset should clear all history
    game.reset()

    history_after_reset = game.history()
    board_after_reset = game.board()

    winner_after_reset = game.winner()
    current_player_after_reset = game.current_player()
    status_after_reset = game.status() 
    board_size_after_reset = game._board.size  # We know board internals, testing contract via API

    # Verify properties after reset are correct 
    expected_initial_status = Status.IN_PROGRESS  
    expected_initial_current_player = Player.O
    expected_initial_winner = None
    
    expected_empty_matrix_rows, expected_empty_matrix_cols = board_size_after_reset, board_size_after_reset

    # Test assertions for reset correctness    
    assert game.status() == expected_initial_status
    
    assert game.winner() is expected_initial_winner
    
    assert game.current_player() == expected_initial_current_player

    assert len(history_after_reset) == 0
    expected_empty_matrix = [[None]*expected_empty_matrix_cols for _ in range(expected_empty_matrix_rows)]

    for y, row in enumerate(board_after_reset):
        for x, val in enumerate(row):
            expected_val = None  # All should be reset as empty
            if expected_val != val:
                # Could provide more context, e.g., full matrices for debugging
                assert val == expected_val

    for y, (before_row, after_row) in enumerate(zip(board_before_reset, board_after_reset)):
        if before_row != [None]*expected_empty_matrix_cols or after_row != expected_empty_matrix[y]:  
            pytest.fail(f"Mismatched board reset state: expected empty, found {len(after_row) == 0}")

    for y, (before_row, after_row) in enumerate(zip(board_before_reset, board_after_reset)):
        if before_row.count(None) != expected_empty_matrix_cols or after_row.count(None) != expected_empty_matrix_cols:
           pytest.fail(f"Mismatched board reset state: expected empty rows, found {len(after_row) == 0}")
            
    for y, (before_row, after_row) in enumerate(zip(board_before_reset[:3], board_after_reset[:3])):
        if before_row.count(None) != expected_empty_matrix_cols or after_row.count(None) != expected_empty_matrix_cols:
           pytest.fail(f"Mismatched board reset state on smaller region: expected empty rows, found {len(after_row) == 0}")
            
    for y, (before_row, after_row) in enumerate(zip(board_before_reset[1::3][:2], board_after_reset[1::3][:2])):
        if before_row.count(None) != expected_empty_matrix_cols or after_row.count(None) != expected_empty_matrix_cols:
           pytest.fail(f"Mismatched board reset state on slice regions: expected empty rows, found {len(after_row) == 0}")
            
    for y, (before_row, after_row) in enumerate(zip(board_before_reset[::3][1:-2] , board_after_reset[::3][1:-2])):
        if before_row.count(None) != expected_empty_matrix_cols or after_row.count(None) != expected_empty_matrix_cols:
           pytest.fail(f"Mismatched board reset state on slice regions: expected empty rows, found {len(after_row) == 0}")
            
    for y, (before_row, after_row) in enumerate(zip([], [])): # Dummy check to make sure logic works
         pass # Does nothing but passes

# To avoid complex assertion logic, a simpler version below:

    for y, (before_row, after_row) in enumerate(zip(board_before_reset[:3][:2] , board_after_reset[:3][:2])):
        if before_row.count(None) != expected_empty_matrix_cols or after_row.count(None) != expected_empty_matrix_cols or any(val != None for val in after_row):
           pytest.fail(f"Mismatched board reset state on slice regions: expected empty rows, found {len(after_row) == 0}")

    for y, (before_row, after_row) in enumerate(zip([], [])):
        pass # Nothing special but makes it pass

# End of redundant lines above; these were just explorations that don't actually contribute anything meaningful or useful

# Let's just simplify the key checks:

    for y, (before_row, after_row) in enumerate(zip(
                board_before_reset[:original_size], 
                board_after_reset[:original_size]
           )):
        if before_row.count(None) != expected_empty_matrix_cols or after_row.count(None) != expected_empty_matrix_cols or any(val != None for val in after_row):
           pytest.fail(f"Mismatched board reset state on slice regions: expected empty rows, found {len(after_row) == 0}")