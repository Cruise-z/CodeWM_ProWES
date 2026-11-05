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
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that Tank can move without errors."""
    tank = Tank(position=(1.0, 1.0))
    
    # This should not raise an exception
    tank.move()
    
    # Position should remain unchanged in this simple implementation
    assert tank.position == (1.0, 1.0)


def test_tank_firing():
    """Test that Tank can fire without errors."""
    tank = Tank()
    
    # This should not raise an exception
    tank.fire()


def test_projectile_movement():
    """Test that Projectile can move without errors."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # This should not raise an exception
    projectile.move()
    
    # Position should be updated based on velocity
    assert projectile.position == (1.0, 1.0)


def test_projectile_interaction():
    """Test that Projectile can interact without errors."""
    projectile = Projectile()
    
    # This should not raise an exception
    projectile.interact()


def test_collision_detection():
    """Test that Collision can detect collisions without errors."""
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # This should not raise an exception
    result = collision.detect(tank, [projectile])
    
    # With default threshold of 1.0, these positions should collide
    assert result is True


def test_collision_with_walls():
    """Test that Collision can detect wall collisions without errors."""
    collision = Collision()
    projectile = Projectile(position=(10.0, 10.0))
    
    # This should not raise an exception
    result = collision.detect_projectile_walls(projectile, (0.0, 5.0, 0.0, 5.0))
    
    # Projectile is outside bounds, so should return True
    assert result is True


def test_game_state_update():
    """Test that State can update without errors."""
    state = State()
    
    # This should not raise an exception
    state.update("tank_hit")
    
    # Check that state was updated
    game_state = state.get_state()
    assert game_state["score"] == 10


def test_game_state_reset():
    """Test that State can reset without errors."""
    state = State()
    
    # Modify state first
    state.update("tank_hit")
    assert state.get_state()["score"] == 10
    
    # Reset should work
    state.reset()
    
    # Check that state was reset
    game_state = state.get_state()
    assert game_state["score"] == 0
    assert game_state["round"] == 1
    assert game_state["is_game_over"] is False


def test_game_run_method():
    """Test that Game.run() executes without errors."""
    game = Game()
    
    # This should not raise an exception
    game.run()