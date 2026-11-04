"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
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
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_existence():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    
    # Check that the method returns expected string
    assert result == "Game is running"


def test_tank_movement():
    """Test that Tank can perform movement action."""
    tank = Tank()
    
    # Since move() currently just prints, we just ensure it doesn't raise an exception
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that Tank can fire a projectile."""
    tank = Tank()
    
    # Since fire() currently just prints, we just ensure it doesn't raise an exception
    try:
        tank.fire()
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement():
    """Test that Projectile can move."""
    projectile = Projectile()
    
    # Since move() currently just prints, we just ensure it doesn't raise an exception
    try:
        projectile.move()
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that Projectile can interact."""
    projectile = Projectile()
    
    # Since interact() currently just prints, we just ensure it doesn't raise an exception
    try:
        projectile.interact()
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    
    # Since detect() currently just returns False, we just ensure it doesn't raise an exception
    try:
        result = collision.detect()
        assert isinstance(result, bool)
    except Exception as e:
        pytest.fail(f"Collision.detect() raised an exception: {e}")


def test_state_update():
    """Test that State can update game state."""
    state = State()
    
    # Since update() currently just prints, we just ensure it doesn't raise an exception
    try:
        state.update()
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_state_get_and_set():
    """Test that State can get and set game state."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    
    # Modify state
    new_state = {"score": 50, "health": 75}
    state.set_state(new_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 50
    assert updated_state["health"] == 75