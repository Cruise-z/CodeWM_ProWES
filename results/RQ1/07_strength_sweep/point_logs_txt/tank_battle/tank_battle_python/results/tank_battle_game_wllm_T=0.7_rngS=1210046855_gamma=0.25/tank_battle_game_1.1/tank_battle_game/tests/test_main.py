"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_can_be_imported():
    """Test that all game components can be imported successfully."""
    # This test ensures that all the necessary modules can be imported
    # without any import errors
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Create an instance of the Game class
    game = Game()
    
    # Verify that the game object was created
    assert game is not None
    
    # Verify that all required components were created
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    
    # Verify that the tank object was created
    assert tank is not None
    
    # Verify default position
    assert tank._position == (0.0, 0.0)
    
    # Verify default direction
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    
    # Verify that the projectile object was created
    assert projectile is not None
    
    # Verify default position
    assert projectile._position == (0.0, 0.0)
    
    # Verify default velocity
    assert projectile._velocity == (0.0, 0.0)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    
    # Verify that the collision object was created
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    
    # Verify that the state object was created
    assert state is not None
    
    # Verify default game data
    expected_data = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False
    }
    assert state._game_data == expected_data


def test_game_run_method_executes():
    """Test that the Game.run() method executes without errors."""
    # Create a game instance
    game = Game()
    
    # This test verifies that the run method doesn't raise exceptions
    # It doesn't verify functional correctness, just that it runs
    try:
        game.run()
        # If we reach here, the method executed without raising an exception
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_core_rule_collision_detection_returns_boolean():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)