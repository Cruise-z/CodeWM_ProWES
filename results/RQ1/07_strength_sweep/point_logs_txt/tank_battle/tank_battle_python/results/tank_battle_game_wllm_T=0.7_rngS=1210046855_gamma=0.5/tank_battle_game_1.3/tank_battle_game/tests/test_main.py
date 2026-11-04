"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0))
    
    # Verify tank initialization
    assert tank._position == (10.0, 10.0)
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(
        position=(5.0, 5.0),
        velocity=(2.0, 3.0)
    )
    
    # Verify projectile initialization
    assert projectile._position == (5.0, 5.0)
    assert projectile._velocity == (2.0, 3.0)
    
    # Test that move method exists and works
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Execute move and verify position change
    original_position = projectile._position
    projectile.move()
    # Position should have changed based on velocity
    expected_x = original_position[0] + projectile._velocity[0]
    expected_y = original_position[1] + projectile._velocity[1]
    assert projectile._position == (expected_x, expected_y)


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision()
    
    # Verify collision detection method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Test simple collision case
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    proj_vel = (1.0, 0.0)
    
    result = collision.detect(tank_pos, proj_pos, proj_vel)
    assert result is True  # Should collide with distance < 1.0
    
    # Test non-collision case
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    proj_vel = (1.0, 0.0)
    
    result = collision.detect(tank_pos, proj_pos, proj_vel)
    assert result is False  # Should not collide with distance > 1.0


def test_game_state_management():
    """Test game state management functionality."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    
    # Test state modification methods
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'decrement_health')
    assert hasattr(state, 'is_game_over')
    assert hasattr(state, 'set_game_over')
    
    # Test incrementing score
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Test decrementing health
    state.decrement_health(20)
    updated_state = state.get_state()
    assert updated_state["health"] == 80
    
    # Test game over status
    state.set_game_over(True)
    assert state.is_game_over() is True