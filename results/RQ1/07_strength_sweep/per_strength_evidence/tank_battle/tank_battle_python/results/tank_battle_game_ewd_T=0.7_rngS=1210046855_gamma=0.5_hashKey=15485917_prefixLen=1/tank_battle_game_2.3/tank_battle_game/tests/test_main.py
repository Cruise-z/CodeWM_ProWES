"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    """Test basic tank movement functionality."""
    tank = Tank((0.0, 0.0))
    
    # Check initial position
    assert tank.get_position() == (0.0, 0.0)
    
    # Move tank
    tank.move((1.0, 1.0))
    
    # Check new position
    assert tank.get_position() == (1.0, 1.0)


def test_projectile_firing_and_movement():
    """Test projectile firing and movement."""
    projectile = Projectile()
    
    # Check initial state
    assert not projectile.is_active()
    assert projectile.get_position() == (0.0, 0.0)
    
    # Fire projectile
    projectile.fire((5.0, 5.0))
    
    # Check active state and position after firing
    assert projectile.is_active()
    assert projectile.get_position() == (5.0, 5.0)
    
    # Move projectile
    projectile.move()
    
    # Check updated position
    assert projectile.get_position() == (6.0, 5.0)


def test_collision_detection():
    """Test collision detection between tank and projectile."""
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


def test_game_state_updates():
    """Test game state update based on collision results."""
    state = State()
    
    # Check initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    
    # Update with collision
    state.update(True)
    assert state.get_score() == 10
    
    # Update with no collision
    state.update(False)
    assert state.get_score() == 10  # Should remain the same
    
    # Update with None (should not affect state)
    state.update(None)
    assert state.get_score() == 10  # Should remain the same
    
    # Test game over condition
    state.reset()  # Reset to initial state
    for _ in range(10):  # Add enough points to trigger game over
        state.update(True)
    assert state.is_game_over()


def test_runtime_wiring():
    """Test that all components can work together as expected."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Test basic orchestration flow
    # Note: This is a simplified test - in a real scenario we'd need a more comprehensive
    # integration test, but this covers the basic wiring
    assert hasattr(game.tank, 'move')
    assert hasattr(game.tank, 'can_fire')
    assert hasattr(game.projectile, 'fire')
    assert hasattr(game.projectile, 'move')
    assert hasattr(game.collision, 'detect')
    assert hasattr(game.state, 'update')