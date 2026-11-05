"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol.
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
    
    # Check that all required components are initialized
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert game._projectile is None
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Since move() just prints a message, we just verify it doesn't raise an exception
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # First fire should succeed
    projectile = tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Second fire should fail due to cooldown
    projectile = tank.fire()
    assert projectile is None


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_pos = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Check that position changed
    final_pos = projectile.get_position()
    assert final_pos[1] > initial_pos[1]  # Y coordinate should increase


def test_collision_detection():
    """Test that the Collision system can detect collisions."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Since the projectile is at (0,0) and tank is at (0,0) by default,
    # they should collide
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """Test that the State system works correctly."""
    state = State()
    
    # Check initial state
    assert state.is_game_over() is False
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Test setting game over
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test score management
    state.increment_score(10)
    assert state.get_score() == 10
    
    # Test round management
    state.next_round()
    assert state.get_round_number() == 2


def test_game_run_method():
    """Test that the Game.run() method can be called without errors."""
    game = Game()
    
    # Just verify that the method can be called and returns a string
    result = game.run()
    assert isinstance(result, str)
    assert len(result) > 0