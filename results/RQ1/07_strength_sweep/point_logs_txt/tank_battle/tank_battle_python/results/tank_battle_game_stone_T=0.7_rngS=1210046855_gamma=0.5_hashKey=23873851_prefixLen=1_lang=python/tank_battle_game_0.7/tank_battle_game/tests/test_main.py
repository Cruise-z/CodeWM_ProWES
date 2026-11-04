"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that all required modules can be imported and that the main game
components interact as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports are already tested by the test runner setup,
    # but we include them here to ensure they're accessible
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can be instantiated and has expected methods."""
    tank = Tank(position=(10.0, 20.0))
    assert tank is not None
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    # Test default position
    assert tank._position == (10.0, 20.0)


def test_projectile_movement():
    """Test that the Projectile class can be instantiated and has expected methods."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    assert projectile is not None
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    # Test initial position and velocity
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (1.0, 2.0)


def test_collision_detection():
    """Test that the Collision class can be instantiated and has expected methods."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, 'detect')
    
    # Create test tank and projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test collision detection with objects that should collide
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)


def test_state_management():
    """Test that the State class can be instantiated and has expected methods."""
    state = State()
    assert state is not None
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    
    # Test initial state
    initial_state = state.get_state()
    assert 'score' in initial_state
    assert 'health' in initial_state
    assert 'level' in initial_state
    assert 'is_game_over' in initial_state


def test_game_run_method():
    """Test that the Game.run() method executes without raising exceptions."""
    game = Game()
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_with_no_collision():
    """Test collision detection between objects that should not collide."""
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(2.0, 2.0))  # Distance > threshold
    
    result = collision.detect(tank, projectile)
    assert result is False


def test_collision_with_collision():
    """Test collision detection between objects that should collide."""
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))  # Distance = threshold
    
    result = collision.detect(tank, projectile)
    assert result is True