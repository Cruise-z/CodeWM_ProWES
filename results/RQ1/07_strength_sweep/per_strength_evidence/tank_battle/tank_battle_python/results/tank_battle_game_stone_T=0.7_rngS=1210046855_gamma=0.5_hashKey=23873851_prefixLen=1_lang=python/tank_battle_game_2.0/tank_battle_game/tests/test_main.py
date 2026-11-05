"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game logic flows as expected.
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
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0, 0)
    assert tank._direction == 0.0


def test_tank_initialization_with_parameters():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(position=(5, 5), direction=45.0)
    assert tank._position == (5, 5)
    assert tank._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_projectile_initialization_with_parameters():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(position=(1.0, 2.0), velocity=(3.0, 4.0))
    assert projectile._position == (1.0, 2.0)
    assert projectile._velocity == (3.0, 4.0)


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test case where collision occurs
    assert collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.0, 0.0)
    ) is True
    
    # Test case where no collision occurs
    assert collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(2.0, 2.0)
    ) is False


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert state.score == 0
    assert state.round_number == 1
    assert state.game_over is False


def test_state_initialization_with_parameters():
    """Test that the State class can be initialized with custom values."""
    state = State(score=50, round_number=3, game_over=True)
    assert state.score == 50
    assert state.round_number == 3
    assert state.game_over is True


def test_state_update():
    """Test that the State class updates correctly based on events."""
    state = State()
    
    # Test updating with collision
    state.update(collision_detected=True)
    assert state.score == 10
    
    # Test updating with projectile destruction
    state.update(projectile_destroyed=True)
    assert state.round_number == 2
    
    # Test updating with both events
    state.update(collision_detected=True, projectile_destroyed=True)
    assert state.score == 20
    assert state.round_number == 3


def test_state_get_state():
    """Test that the State class returns the correct state dictionary."""
    state = State(score=100, round_number=5, game_over=True)
    expected_state = {
        "score": 100,
        "round_number": 5,
        "game_over": True
    }
    assert state.get_state() == expected_state


def test_state_reset():
    """Test that the State class can be reset to initial values."""
    state = State(score=100, round_number=5, game_over=True)
    state.reset()
    assert state.score == 0
    assert state.round_number == 1
    assert state.game_over is False


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    # This test mainly ensures the method exists and runs without throwing exceptions
    # The actual behavior is tested through component-specific tests
    try:
        game.run()
        assert True  # If we reach here, no exception was thrown
    except Exception:
        pytest.fail("Game.run() method raised an exception")