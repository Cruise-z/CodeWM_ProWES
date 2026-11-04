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
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Since move() just prints a message, we'll test that it doesn't raise an exception
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank can fire."""
    tank = Tank()
    
    # Since fire() just prints a message, we'll test that it doesn't raise an exception
    try:
        tank.fire()
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile()
    
    # Since move() just prints a message, we'll test that it doesn't raise an exception
    try:
        projectile.move()
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that the Projectile can interact."""
    projectile = Projectile()
    
    # Since interact() just prints a message, we'll test that it doesn't raise an exception
    try:
        projectile.interact()
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test that the Collision can detect collisions."""
    collision = Collision()
    
    # Since detect() returns a boolean, we'll test that it returns a value without raising an exception
    try:
        result = collision.detect()
        assert isinstance(result, bool)
    except Exception as e:
        pytest.fail(f"Collision.detect() raised an exception: {e}")


def test_state_update():
    """Test that the State can update."""
    state = State()
    
    # Since update() just prints a message, we'll test that it doesn't raise an exception
    try:
        state.update()
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_game_run_method():
    """Test that the Game can run without errors."""
    game = Game()
    
    # Since run() calls all the component methods, we'll test that it doesn't raise an exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_state_get_and_set():
    """Test that the State can get and set its internal data."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    
    # Set new state
    new_state = {"score": 50, "tank_health": 80}
    state.set_state(new_state)
    
    # Verify the state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 50
    assert updated_state["tank_health"] == 80
    assert updated_state["enemy_health"] == 100  # Should remain unchanged