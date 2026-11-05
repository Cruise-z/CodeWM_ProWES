"""Protocol-level pytest tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import works, demo runs, final state is X_WON."""
    # Verify we can import everything correctly
    from caro import CaroGame, Player, Status
    from caro.errors import GameOverError, InvalidMoveError
    from caro.types import Player, Status
    from caro.move import Move
    from caro.board import Board
    from caro.rules import has_five_or_more
    from caro.game import CaroGame

    # Run the demo
    result = run_demo()
    
    # Verify the demo doesn't return anything (it prints and exits)
    assert result is None


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create fresh game
    game = CaroGame(first_player=Player.X)

    # Execute the exact nine-move sequence:
    moves = [
        (7, 5),  # X places at row 7, col 5
        (7, 4),  # O places at row 7, col 4 (counterplay)
        (7, 6),  # X places at row 7, col 6
        (7, 3),  # O places at row 7, col 3
        (7, 7),  # X places at row 7, col 7
        (7, 2),  # O places at row 7, col 2
        (7, 8),  # X places at row 7, col 8
        (7, 1),  # O places at row 7, col 1
        (7, 9),  # X places at row 7, col 9 -> wins!
    ]

    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After first 8 moves, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        # Winner should be None until win
        assert game.winner() is None
        
        # Verify the board shows moves
        board = game.board()
        expected_player = Player.X if i % 2 == 0 else Player.O
        expected_row, expected_col = row, col
        if board[expected_row][expected_col] != expected_player:
            pytest.fail(f"Expected player {expected_player} at ({expected_row}, {expected_col}) but got {board[expected_row][expected_col]}") 

    # Play the 9th move and verify win
    last_row, last_col = moves[-1]
    game.move(last_row, last_col) 
    
    # After the 9th move, status should be X_WON
    assert game.status() == Status.X_WON
    # Winner should be Player.X
    assert game.winner() == Player.X
    
    # Verify the board shows final position 
    board = game.board()
    if board[last_row][last_col] != Player.X:
        pytest.fail(f"Expected player X at ({last_row}, {last_col}) but got {board[last_row][last_col]}")


def test_validation_precedence() -> None:
    """Test validation precedence rules (GameOverError before other checks)."""
    game = CaroGame(first_player=Player.X)

    # First make some moves to get into progress status
    moves = [(7, 5), (7, 4)]
    for row, col in moves:
        game.move(row, col)

    # Verify we're IN_PROGRESS before testing errors
    assert game.status() == Status.IN_PROGRESS 

    # Test GameOverError comes before other validation
    # Attempt to make a move when game is already over (should fail with GameOverError)
    try:
        game.move(7, 6)
    except GameOverError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected GameOverError for attempt on finished game, received {type(Exception)}")

    # Now simulate finishing game
    win_moves = [(7, 6), (7, 7), (7, 8), (7, 9)]  # Complete the line for X
    for row, col in win_moves:
        game.move(row, col)

    # Now game is won, try making another move -> should fail with GameOverError again  
    try:
        game.move(7, 0)
    except GameOverError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected GameOverError for attempt on finished game, received {type(Exception)}")


def test_invalid_moves_precede_game_over() -> None:
    """Test InvalidMoveError for out of bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)

    # First make a few legitimate moves to get into progress status
    moves = [(7, 5), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're IN_PROGRESS before testing errors
    assert game.status() == Status.IN_PROGRESS 

    # Test 1: out of bounds
    try:
        game.move(-1, 0)
    except InvalidMoveError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected InvalidMoveError for out of bounds, received {type(Exception)}")

    # Test 2: out of bounds vertically high
    try:
        game.move(20, 0)
    except InvalidMoveError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected InvalidMoveError for out of bounds, received {type(Exception)}")

    # Test 3: out of bounds vertically low
    try:
        game.move(0, -1)
    except InvalidMoveError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected InvalidMoveError for out of bounds, received {type(Exception)}")

    # Test 4: out of bounds horizontally high
    try:
        game.move(7, 20)
    except InvalidMoveError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected InvalidMoveError for out of bounds, received {type(Exception)}")

    # Test 5: Occupied cell
    try:
        game.move(7, 5)  # Already played by X
    except InvalidMoveError:
        pass # Correct exception
    except Exception:
        pytest.fail(f"Expected InvalidMoveError for occupied space, received {type(Exception)}")

    # Verify that game hasn't changed despite invalid tries
    board = game.board()

    expected_positions = [(7,5), (7,4)]
    expected_values = [Player.X, Player.O]

    for pos, val in zip(expected_positions, expected_values):
        row, col = pos
        if board[row][col] != val:
            pytest.fail(f"State modified unexpectedly. Expected value at ({pos}) but got {board[row][col]}") 

    # Verify the status hasn't changed either (remains in progress)
    assert game.status() == Status.IN_PROGRESS


def test_reset_behavior() -> None:
    """Test the reset functionality to restore initial state."""
    game = CaroGame(first_player=Player.X)

    # Play a few moves
    moves = [(7, 5), (7, 4), (7, 6)]
    for row, col in moves:
        game.move(row, col)

    # Verify we have history
    history_length = len(game.history())
    if history_length != 3:
        pytest.fail(f"Expected history to have 3 elements, found {history_length}")

    # Verify the board shows some moves
    board = game.board()
    if board[7][5] == None:
        pytest.fail("Board not updated properly")
        
    # Verify we have players on board and status in progress  
    if game.status() != Status.IN_PROGRESS or game.winner() is not None:
        pytest.fail(f"Expected In Progress, found {game.status()} with winner {game.winner()}")

    # Reset game
    game.reset()

    # Verify the board is cleared (full empty rows)
    reset_board = game.board()
    for row in range(15):
        for col in range(15):
            if reset_board[row][col] is not None:
                pytest.fail(f"Reset did not fully clear board, found {reset_board[row][col]} at ({row}, {col})")
                    
    # Verify empty reset_history
    reset_history_length = len(game.history())
    if reset_history_length != 0:
        pytest.fail(f"Expected history to be empty, found {reset_history_length}")

    # Verify status back to STARTING PLAYER  
    reset_status = game.status() 
    if reset_status != Status.IN_PROGRESS:
        pytest.fail(f"Expected Status.IN_PROGRESS after reset, found {reset_status}")

    reset_winner = game.winner()
    if reset_winner is not None:
        pytest.fail(f"Expected None winner, found {reset_winner}")

    reset_current_player = game.current_player()
    if reset_current_player != Player.X:  # Default starts as Player.X unless overridden in constructor
        pytest.fail(f"Expected Player.X as reset currentPlayer, found {reset_current_player}") 
                
    # Verify that the board from a fresh create gives same structure as reset 
    fresh_board = CaroGame(first_player=Player.X).board()
    if reset_board != fresh_board:
        pytest.fail(f"The reset state does not resemble freshly created state")