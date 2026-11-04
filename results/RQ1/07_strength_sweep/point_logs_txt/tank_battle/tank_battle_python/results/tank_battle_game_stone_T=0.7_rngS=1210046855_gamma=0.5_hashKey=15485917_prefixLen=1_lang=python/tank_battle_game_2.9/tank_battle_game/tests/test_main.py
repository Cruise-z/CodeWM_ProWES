"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core rule
functionality work as expected according to the protocol.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can perform movement."""
    tank = Tank()
    
    # Since move() is currently a placeholder, we just verify it exists
    # and doesn't raise an exception
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Since fire() is currently a placeholder, we just verify it exists
    # and doesn't raise an exception
    try:
        tank.fire()
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Since move() is currently a placeholder, we just verify it exists
    # and doesn't raise an exception
    try:
        projectile.move()
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Since interact() is currently a placeholder, we just verify it exists
    # and doesn't raise an exception
    try:
        projectile.interact()
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test with overlapping circles
    result = collision.detect((0, 0), (1, 0), 1.0, 1.0)
    assert result is True
    
    # Test with non-overlapping circles
    result = collision.detect((0, 0), (3, 0), 1.0, 1.0)
    assert result is False


def test_state_update():
    """Test that the State class can update the game state."""
    state = State()
    
    # Initial state check
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state
    state.update()
    
    # After update, score should increase
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["round"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None


def test_state_reset():
    """Test that the State class can reset the game state."""
    state = State()
    
    # Modify state
    state.update()
    modified_state = state.get_state()
    assert modified_state["score"] == 10
    
    # Reset state
    state.reset()
    
    # Check that state is reset
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # Since run() calls all component methods, we just verify it doesn't raise
    # an exception. Note: this is a basic smoke test.
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")