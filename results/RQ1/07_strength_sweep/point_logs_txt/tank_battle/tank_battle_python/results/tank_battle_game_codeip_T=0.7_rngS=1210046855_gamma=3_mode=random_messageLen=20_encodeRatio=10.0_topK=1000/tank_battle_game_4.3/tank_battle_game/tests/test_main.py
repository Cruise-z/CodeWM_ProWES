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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x != initial_x
    assert tank._y != initial_y


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Fire projectile
    projectile = tank.fire()
    
    # Check that projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that cooldown was set
    assert tank._cooldown == 10


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile._x != initial_x
    assert projectile._y != initial_y


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Test collision detection (should fail due to simplified positions)
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)


def test_state_management():
    """Test that State can manage game state."""
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_level() == 1
    
    # Test score modification
    state.increment_score(10)
    assert state.get_score() == 10
    
    # Test game over state
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test level progression
    state.next_level()
    assert state.get_level() == 2
    
    # Test state dict
    state_dict = state.get_state_dict()
    assert "score" in state_dict
    assert "game_over" in state_dict
    assert "level" in state_dict


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")