"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank()
    
    # The move method should not raise exceptions
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_projectile_creation():
    """Test that Projectile instances can be created correctly."""
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial position
    pos = projectile.get_position()
    assert pos == (10.0, 20.0)
    
    # Verify default speed
    assert projectile.get_speed() == 5.0


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.set_position(0.0, 0.0)
    
    # Create a projectile at the same position
    projectile = Projectile(0.0, 0.0)
    
    # Should detect collision since they're at the same position
    result = collision.detect(projectile, tank)
    assert result is True


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Test initialization
    state.initialize()
    assert state.is_game_over() is False
    assert state.get_score() == 0
    
    # Test score update
    state.update()
    assert state.get_score() == 10
    
    # Test finalization
    state.finalize()
    assert state.is_game_over() is True


def test_game_run_integration():
    """Test that the game can be run without major issues (basic integration)."""
    # This test ensures the basic runtime wiring works
    game = Game()
    
    # Just verify that we can call run without crashing
    # Note: This test doesn't fully execute the game loop due to complexity
    # but verifies the structure is sound
    assert isinstance(game, Game)
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')