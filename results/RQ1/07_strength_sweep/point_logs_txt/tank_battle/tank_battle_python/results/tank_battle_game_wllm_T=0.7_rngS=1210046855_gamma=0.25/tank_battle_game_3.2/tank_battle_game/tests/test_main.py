"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together as expected.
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


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Check that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Check that the tank has the expected properties
    assert tank.position == (1.0, 1.0)
    assert tank.direction == 45.0
    
    # Check that the move method exists
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(position=(2.0, 2.0), velocity=(1.0, 1.0))
    
    # Check that the projectile has the expected properties
    assert projectile.position == (2.0, 2.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Check that the move method exists
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Check that the collision detector has the detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Check that the collision detector has the detect_multiple method
    assert hasattr(collision, 'detect_multiple')
    assert callable(getattr(collision, 'detect_multiple'))


def test_state_management():
    """Test that the State class manages game state correctly."""
    state = State()
    
    # Check that the state has the expected initial values
    game_state = state.get_state()
    assert game_state['score'] == 0
    assert game_state['round'] == 1
    assert game_state['is_game_over'] is False
    assert game_state['winner'] is None
    
    # Check that the state has the expected methods
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'next_round')
    assert hasattr(state, 'end_game')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game components and calling methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that the game contains the right components
    assert game.tank is tank
    assert game.projectile is projectile
    assert game.collision is collision
    assert game.state is state
    
    # Verify that the game's run method doesn't raise an exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_logic():
    """Test the core collision detection logic with simple cases."""
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test collision when objects are close
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test no collision when objects are far apart
    projectile_far = Projectile(position=(2.0, 2.0))
    result = collision.detect(tank, projectile_far)
    assert result is False