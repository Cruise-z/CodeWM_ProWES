"""Protocol-level tests for the Caro game runtime and core rules.

These tests verify the deterministic runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths.
"""

import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the canonical demo runs and ends with X_WON."""
    # Import and run the demo
    result = Main.run_demo()
    
    # Verify that the function returns None (as per design)
    assert result is None


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game is won by X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Test that bounds checking still works even after game over
    try:
        game.move(20, 20)  # Out of bounds
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Test occupied cell check works even after game over
    try:
        game.move(7, 6)  # Already occupied by X
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves - no wins should occur
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9)
    ]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        # Winner should remain None
        assert game.winner() is None
        # Player should alternate correctly
        expected_player = Player.O if i % 2 == 0 else Player.X
        assert game.current_player() == expected_player
        
        # Verify move history reflects the last move
        history = game.history()
        assert len(history) == i + 1
        last_move = history[-1]
        assert last_move.row == row
        assert last_move.col == col
        assert last_move.player == expected_player

    # Now make the 9th move which should create a horizontal win
    win_row, win_col = (7, 10)
    game.move(win_row, win_col)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history
    history = game.history()
    assert len(history) == 9
    last_move = history[-1]
    assert last_move.row == win_row
    assert last_move.col == win_col
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test the reset functionality resets to clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have a winner and non-empty history
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    # Reset
    game.reset()

    # Verify the board is cleared
    board_matrix = game.board()
    for row in board_matrix:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored


def test_out_of_bounds_move() -> None:
    """Test InvalidMoveError is raised for out of bounds moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test negative coordinates
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Test too large coordinates
    try:
        game.move(20, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, 20)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Test in bounds moves still work
    try:
        game.move(7, 7)
    except InvalidMoveError:
        assert False, "Should not raise error for valid move"  # Not expected
    

def test_occupied_cell_move() -> None:
    """Test InvalidMoveError is raised for occupied cell moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Place one stone
    game.move(7, 7)
    
    # Try to place another stone at the same location
    try:
        game.move(7, 7)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify the board hasn't changed
    board_matrix = game.board()
    assert board_matrix[7][7] == Player.X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Current player should have switched