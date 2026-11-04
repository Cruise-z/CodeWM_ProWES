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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank((0.0, 0.0))
    
    # Check initial position
    assert tank.get_position() == (0.0, 0.0)
    
    # Move the tank
    tank.move((1.0, 1.0))
    
    # Check new position
    assert tank.get_position() == (1.0, 1.0)


def test_projectile_firing_and_movement():
    """Test that the Projectile can be fired and moved."""
    projectile = Projectile()
    
    # Check initial state
    assert not projectile.is_active()
    assert projectile.get_position() == (0.0, 0.0)
    
    # Fire the projectile
    projectile.fire((5.0, 5.0))
    
    # Check that it's now active and at correct position
    assert projectile.is_active()
    assert projectile.get_position() == (5.0, 5.0)
    
    # Move the projectile
    projectile.move()
    
    # Check updated position
    assert projectile.get_position() == (6.0, 5.0)


def test_collision_detection():
    """Test that the Collision class detects collisions correctly."""
    collision = Collision()
    
    # Test collision when objects are close
    result = collision.detect((0.0, 0.0), (0.5, 0.5))
    assert result is True
    
    # Test no collision when objects are far apart
    result = collision.detect((0.0, 0.0), (2.0, 2.0))
    assert result is False
    
    # Test with None inputs
    result = collision.detect(None, (1.0, 1.0))
    assert result is None


def test_state_updates():
    """Test that the State class updates correctly based on collision results."""
    state = State()
    
    # Check initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    assert state.get_round_number() == 1
    
    # Update with collision
    state.update(True)
    assert state.get_score() == 10
    
    # Update with no collision
    state.update(False)
    assert state.get_score() == 10  # Should remain the same
    
    # Update with None (should not change anything)
    state.update(None)
    assert state.get_score() == 10  # Should remain the same
    
    # Test game over condition
    # First reset to ensure we're at a clean state
    state.reset()
    # Simulate enough points to trigger game over
    for _ in range(10):
        state.update(True)
    
    assert state.is_game_over()


def test_runtime_wiring():
    """Test the basic runtime wiring of the system."""
    # This test ensures all components can work together as expected
    game = Game()
    
    # Verify all components are properly instantiated
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that the basic methods exist and can be called
    # This is a simple smoke test to ensure the wiring works
    assert hasattr(game.tank, 'move')
    assert hasattr(game.tank, 'can_fire')
    assert hasattr(game.tank, 'get_position')
    
    assert hasattr(game.projectile, 'fire')
    assert hasattr(game.projectile, 'move')
    assert hasattr(game.projectile, 'get_position')
    
    assert hasattr(game.collision, 'detect')
    
    assert hasattr(game.state, 'update')
    assert hasattr(game.state, 'get_score')
    assert hasattr(game.state, 'is_game_over')