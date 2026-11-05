"""Test suite for the Caro game main demo execution and core functionality."""

import Main
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_demo_runtime_wiring():
    """Verify that running the demo creates a properly configured game."""
    # Act
    final_game = Main.run_demo()
    
    # Assert
    assert isinstance(final_game, CaroGame)
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # O's turn should have been toggled but not executed


def test_validation_precedence_gameover_error():
    """Verify GameOverError is raised before any other validation on ended games."""
    # Arrange
    game = CaroGame(first_player=Player.X)
    
    # Make moves to end the game
    moves_to_end = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X (win)
    ]
    for row, col in moves_to_end:
        game.move(row, col)
        
    # Ensure game is ended
    assert game.status() == Status.X_WON
    
    # Act & Assert: GameOverError before any other checks
    try:
        game.move(0, 0)  # Attempt another move
        assert False, "Expected GameOverError"
    except GameOverError:
        pass  # Expected
    except Exception as e:
        assert False, f"Expected GameOverError, got {type(e).__name__}: {e}"


def test_validation_precedence_invalid_move_errors():
    """Verify InvalidMoveError is raised correctly for out-of-bounds and occupied cells in IN_PROGRESS games."""
    # Arrange
    game = CaroGame(first_player=Player.X)
    # Make one initial move to keep the game in progress
    game.move(0, 0) 
    
    # Act & Assert: InvalidMoveError on out-of-bounds
    try:
        game.move(-1, 0)  # Invalid row (out of bounds)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    except Exception as e:
        assert False, f"Expected InvalidMoveError, got {type(e).__name__}: {e}"
    
    try:
        game.move(0, 15)  # Invalid col (out of bounds)
        assert False, "Expected InvalidMoveError"  
    except InvalidMoveError:
        pass  # Expected
    except Exception as e:
        assert False, f"Expected InvalidMoveError, got {type(e).__name__}: {e}"
    
    # Act & Assert: InvalidMoveError on occupied position (while in progress)
    try:
        game.move(0, 0)   # Position already occupied
        assert False, "Expected InvalidMoveError"  # Not expected, game should still be IN_PROGRESS after first move
    except InvalidMoveError:   
        pass  # We expect this since the cell is occupied
    except Exception as e:
        assert False, f"Expected InvalidMoveError, got {type(e).__name__}: {e}" 

    # Verify state remains untouched after InvalidMoveErrors
    assert game.current_player() == Player.O   # O's turn
    assert game.status() == Status.IN_PROGRESS  # Game still in progress
    assert game.board()[0][0] is Player.X      # Original move still there (no change)
    assert len(game.history()) == 1            # No extra history


def test_canonical_nine_move_horizontal_win():
    """Verify that playing the canonical nine moves results in an X win exactly on the ninth move."""
    # Act
    final_game = Main.run_demo()
    
    # Assert: Check the final game conditions
    assert final_game.status() == Status.X_WON, "Game should have ended in X_WON"

    # Validate history shows exact nine moves made in correct sequence  
    expected_moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X (wins) 
    ]
    actual_moves = [(m.row, m.col) for m in final_game.history()]  # Type-safe iteration
    assert len(actual_moves) == 9
    assert actual_moves == expected_moves

    # Verify winner is X
    assert final_game.winner() is Player.X

    # Ensure last move indeed triggered the win by X
    last_move = final_game.history()[-1] 
    assert (last_move.row == 7 and last_move.col == 8)
    assert last_move.player == Player.X


def test_reset_behavior():
    """Verify that resetting the game returns to clean initial state."""
    # Arrange - Get final game after demo  
    final_game = Main.run_demo() 
    
    # Act - Reset the game
    final_game.reset()
    
    # Assert: State restoration 
    assert final_game.status() == Status.IN_PROGRESS  # Back to fresh start
    assert final_game.current_player() is Player.X   # First player restored
    assert final_game.winner() is None               # No winner anymore
    
    # Check board cleared  
    board = final_game.board()   
    assert len(board) == 15                          # Correct board dimensions
    assert len(board[0]) == 15                       # Correct board dimensions
    assert all(cell is None for row in board for cell in row)   # All empty

    # Check history is cleared  
    assert len(final_game.history()) == 0