"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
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
    
    # Check that all required components are created
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x != initial_x or tank._y != initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that tank cannot fire again immediately
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile._x != initial_x or projectile._y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Set tank position to match projectile position
    tank._x = 0.0
    tank._y = 0.0
    
    # Create collision detector
    collision = Collision()
    
    # Check collision detection
    result = collision.detect(projectile, tank)
    assert result is True


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Store initial state
    initial_score = state._game_data["score"]
    initial_round = state._game_data["round"]
    
    # Update state
    state.update()
    
    # Check that state has updated
    assert state._game_data["score"] == initial_score + 1
    assert state._game_data["round"] == initial_round


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # This test ensures that all modules can be imported and connected
    game = Game()
    
    # Verify all components are accessible
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify methods exist
    assert callable(getattr(game, 'run', None))
    
    # Verify tank methods exist
    assert callable(getattr(game._tank, 'move', None))
    assert callable(getattr(game._tank, 'fire', None))
    assert callable(getattr(game._tank, 'can_fire', None))
    
    # Verify projectile methods exist
    assert callable(getattr(game._projectile, 'move', None))
    assert callable(getattr(game._projectile, 'interact', None))
    assert callable(getattr(game._projectile, 'get_position', None))
    assert callable(getattr(game._projectile, 'is_active', None))
    
    # Verify collision methods exist
    assert callable(getattr(game._collision, 'detect', None))
    
    # Verify state methods exist
    assert callable(getattr(game._state, 'update', None))
    assert callable(getattr(game._state, 'get_state', None))
    assert callable(getattr(game._state, 'reset', None))