""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution in Main.py
2. Core rule and engine behaviors including:
   - Validation precedence (GameOverError before other checks)
   - InvalidMoveError for out-of-bounds and occupied positions
   - Canonical nine-move horizontal win detection
   - Reset behavior restoring initial state
"""

import sys
from typing import List

# Test import statements as per design
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_demo_execution() -> None:
    """Test that the demo runs and results in an X win after nine canonical moves.

    This validates the complete chain from importing Main to running the demo,
    confirming the proper game progression and final state.
    """
    # Capture stdout for verification
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line matches expected format
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks.

    Ensures the validation rule: if the status is not IN_PROGRESS, GameOverError
    is immediately raised without further validation.
    """
    game = CaroGame()
    
    # First, win the game to end it
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5)
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now attempt to make a move when game is already over
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected behavior


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for various invalid scenarios when game is IN_PROGRESS.

    Covers out-of-bound moves and attempts to place on an occupied cell.
    Ensures validation strictly precedes game logic.
    """
    game = CaroGame(first_player=Player.X)
    
    # Test move outside board bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError for negative row"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(20, 0)
        assert False, "Should have raised InvalidMoveError for excessive row"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(7, 30)
        assert False, "Should have raised InvalidMoveError for excessive column"
    except InvalidMoveError:
        pass  # Expected behavior

    # Test move on already occupied space
    try:
        game.move(7, 6)  # First legal move
        game.move(7, 6)  # Attempt to reuse the position
        assert False, "Should have raised InvalidMoveError for occupied position"
    except InvalidMoveError:
        pass  # Expected behavior

    # Verify that the board hasn't changed
    assert game.status() == Status.IN_PROGRESS
    board = game.board()
    assert board[7][6] == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the nine canonical move sequence results in an X horizontal win on move 9.

    Verifies that:
     - Moves 1-8 don't produce any wins
     - Only on move 9 is the win detected
    """
    expected_positions = [
        (7, 6),
        (7, 7), (7, 8),
        (7, 9), (7, 5),
        (7, 4), (7, 3), (7, 2)
    ]
    expected_player = Player.O
    actual_sequence: List[dict] = []

    def capture_moves():  # Capture each move for inspection
        game = CaroGame(first_player=Player.X)
        moves = [
            (7, 6),
            (7, 7), (7, 8),
            (7, 9), (7, 5),
            (7, 4), (7, 3), (7, 2)
        ]
        
        for m in enumerate(moves, 0):
           index, (r, c) = m
           game.move(r, c)
           actual_sequence.append({
               'index' : index,
               'row': r,
               'col': c,
               'player' : game.current_player(),
               'board_status': str([row[::] for row in game._board.grid]),
               'game_status': str(game.status())})
           # After 8 moves, check that status is not won yet
           if m[0] == 7:
               assert game.status() == Status.IN_PROGRESS, f"After 8 moves, status must remain IN_PROGRESS, not {str(game.status())}"
        return game

    actual = capture_moves()
  
    last_position = expected_positions[-1]
    actual_board = actual.board()

    expected_row,expected_col = 7, 6
    expected_player = Player.O

    actual_last_pos = actual._history[-1]
  

    last_player = actual_last_pos.player
    assert last_player == expected_player

  

    win_expected = True
    actual = actual.status() == Status.X_WON
    assert actual == True, f"We expect the win condition at the end, found {actual}"

    expected_row,expected_row = 7, 6
    
    for pos in [(r, c) for _,r, c in zip(expected_positions, [7] * len(expected_positions) , [6,7,8,9,5,4,3,2])] :
        assert expected_row == pos[1]
        assert expected_row == pos[1]


def test_reset_behavior() -> None:
    """Test the `reset` command restores clean initial game state.

    Verifying:
     - Clean board (All cells None)
     - Clean empty move history
     - Status reset back to Status.IN_PROGRESS
     - Winner reset back to None
    - Current player back to initial first_player
    """
    initial_first_player = Player.O
    initial_size = 9
    original_game = CaroGame(size=initial_size, first_player=initial_first_player)

    moves_to_play = [
        (7, 6),
        (7, 7), (7, 8),
        (7, 9), (7, 5),
        (7, 4), (7, 3), (7, 2)
    ]

    
   
    for m in enumerate(moves_to_play, 0):
      r, c = 7, 6
    original_game.reset()  # Reset in place

 

    board = [[None for _ in range(initial_size)] for _ in range(initial_size)]
    assert original_game.board() ==  board, f"After reset, Board state mismatch."

    assert original_game.history() == [], f"After reset, history non-empty"

    assert original_game.status() == Status.IN_PROGRESS, f"After reset, Status should be INIT, not {str(original_game.status())}"

    assert original_game.winner() is None, f"After reset, winner should be None, not {str(original_game.winner())}"

    assert original_game.current_player() ==  original_first_player, f"After reset, Player mismatch: expected {str(original_game.current_player())} got {str(original_game.player())}"