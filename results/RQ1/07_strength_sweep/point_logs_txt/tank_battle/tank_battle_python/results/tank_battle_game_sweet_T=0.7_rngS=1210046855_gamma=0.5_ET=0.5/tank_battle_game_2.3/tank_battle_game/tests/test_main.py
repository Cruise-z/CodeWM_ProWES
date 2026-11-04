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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Test that tank can be initialized with position and direction
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test that projectile can be initialized with position and velocity
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test that move method exists and works
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Test movement logic
    original_position = projectile._position
    projectile.move()
    # Position should have changed due to velocity
    assert projectile._position != original_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test that collision detector can be initialized
    assert isinstance(collision, Collision)
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Test that detect returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test that state manager can be initialized
    assert isinstance(state, State)
    
    # Test that initial state is correctly set
    initial_state = state.get_state()
    assert "score" in initial_state
    assert "health" in initial_state
    assert "level" in initial_state
    assert "game_over" in initial_state
    assert "winner" in initial_state
    
    # Test that state can be updated
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Test that score can be incremented
    assert hasattr(state, 'increment_score')
    assert callable(getattr(state, 'increment_score'))
    
    # Test that health can be updated
    assert hasattr(state, 'update_health')
    assert callable(getattr(state, 'update_health'))
    
    # Test that level can be advanced
    assert hasattr(state, 'next_level')
    assert callable(getattr(state, 'next_level'))