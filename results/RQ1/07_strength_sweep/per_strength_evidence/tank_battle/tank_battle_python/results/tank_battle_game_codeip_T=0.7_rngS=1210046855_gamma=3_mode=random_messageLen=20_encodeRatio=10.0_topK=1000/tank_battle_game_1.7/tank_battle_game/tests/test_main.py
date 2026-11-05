"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.position == (0.0, 0.0)
    assert projectile.direction == 0.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_data = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False
    }
    assert state.game_data == expected_data


def test_game_components_existence():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection_returns_bool():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_update_changes_score_and_round():
    """Test that state update changes score and round values."""
    state = State()
    
    # Store initial values
    initial_score = state.game_data["score"]
    initial_round = state.game_data["round"]
    
    # Update state
    state.update()
    
    # Check that values have changed
    assert state.game_data["score"] == initial_score + 10
    assert state.game_data["round"] == initial_round + 1


def test_runtime_wiring_main_function_exists():
    """Test that the main function exists and is callable."""
    from Main import main
    assert callable(main)