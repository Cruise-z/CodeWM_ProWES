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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank(x=0.0, y=0.0, direction=45.0)
    
    # This should not raise an exception
    tank.move(distance=1.0)


def test_tank_firing():
    """Test that the Tank class can fire without errors."""
    tank = Tank()
    
    # This should return a boolean value
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile(x=0.0, y=0.0, direction=45.0, speed=5.0)
    
    # This should not raise an exception
    projectile.move(distance=1.0)


def test_projectile_interaction():
    """Test that the Projectile class can interact without errors."""
    projectile = Projectile()
    
    # This should return a boolean value
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test valid collision case
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test non-collision case
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False
    
    # Test invalid input
    result = collision.detect("invalid", proj_pos)
    assert result is None


def test_game_state_update():
    """Test that the State class can update game state correctly."""
    state = State()
    
    # Test collision detection effect
    updated_state = state.update(collision_detected=True)
    assert updated_state["lives"] == 2
    
    # Test projectile destruction effect
    updated_state = state.update(projectile_destroyed=True)
    assert updated_state["score"] == 10
    
    # Test win condition
    state.reset()
    for _ in range(10):
        state.update(projectile_destroyed=True)
    updated_state = state.update()
    assert updated_state["game_over"] is True
    assert updated_state["winner"] == "player"


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise an exception
    game.run()


def test_runtime_wiring():
    """Test that all components are properly wired together in the game."""
    game = Game()
    
    # Verify that we can access all components through the game instance
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that each component has the expected methods
    assert callable(getattr(game._tank, 'move', None))
    assert callable(getattr(game._tank, 'fire', None))
    assert callable(getattr(game._projectile, 'move', None))
    assert callable(getattr(game._projectile, 'interact', None))
    assert callable(getattr(game._collision, 'detect', None))
    assert callable(getattr(game._state, 'update', None))
    assert callable(getattr(game._state, 'get_state', None))
    assert callable(getattr(game._state, 'reset', None))