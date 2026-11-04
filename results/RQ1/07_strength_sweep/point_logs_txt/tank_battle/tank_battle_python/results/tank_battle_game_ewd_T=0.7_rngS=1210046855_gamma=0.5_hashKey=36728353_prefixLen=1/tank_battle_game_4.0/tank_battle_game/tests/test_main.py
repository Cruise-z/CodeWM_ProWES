"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Verify that all core modules can be imported and instantiated
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the run method can be called without error
    try:
        game.run()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    # Create a tank and projectile at known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # With a threshold of 1.0, these positions should collide
    # Distance = sqrt((0.5-0.0)^2 + (0.5-0.0)^2) = sqrt(0.5) ≈ 0.707
    # Which is less than 1.0, so they should collide
    assert result is True


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['level'] == 1
    assert initial_state['game_over'] is False
    
    # Test updating score
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state['score'] == 10
    
    # Test updating health
    state.update_health(-20)
    updated_state = state.get_state()
    assert updated_state['health'] == 80
    
    # Test setting game over
    state.set_game_over(True)
    assert state.is_game_over() is True


def test_tank_movement_and_firing():
    """Test that tank movement and firing methods exist and can be called."""
    tank = Tank()
    
    # Test that methods exist and don't raise exceptions
    try:
        tank.move()
        tank.fire()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Tank movement or firing raised an exception")


def test_projectile_movement_and_interaction():
    """Test that projectile movement and interaction methods exist and can be called."""
    projectile = Projectile()
    
    # Test that methods exist and don't raise exceptions
    try:
        projectile.move()
        projectile.interact()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Projectile movement or interaction raised an exception")