"""
Protocol test for the tank battle game.

This test file ensures the basic runtime wiring and one small core rule
are working correctly according to the protocol requirements.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the tank can move."""
    tank = Tank()
    
    # Since move() just prints a message, we verify it can be called
    # without exception
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the tank can fire a projectile."""
    tank = Tank()
    
    # Since fire() just prints a message, we verify it can be called
    # without exception
    try:
        tank.fire()
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement():
    """Test that the projectile can move."""
    projectile = Projectile()
    
    # Since move() just prints a message, we verify it can be called
    # without exception
    try:
        projectile.move()
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that the projectile can interact with environment."""
    projectile = Projectile()
    
    # Since interact() just prints a message, we verify it can be called
    # without exception
    try:
        projectile.interact()
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test that collision detection works with simple case."""
    tank = Tank((0.0, 0.0))
    projectile = Projectile((5.0, 5.0))
    collision = Collision()
    
    # Test collision detection - should return False since distance > 10
    result = collision.detect(tank, projectile)
    assert result is False


def test_game_state_update():
    """Test that game state can be updated."""
    state = State()
    
    # Since update() just prints a message, we verify it can be called
    # without exception
    try:
        state.update()
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # Since run() calls all the component methods, we verify it can be called
    # without exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_properties():
    """Test tank properties access."""
    tank = Tank((10.0, 20.0))
    
    assert tank.position == (10.0, 20.0)
    assert tank.health == 100


def test_projectile_properties():
    """Test projectile properties access."""
    projectile = Projectile((10.0, 20.0), (1.0, 1.0))
    
    assert projectile.position == (10.0, 20.0)
    assert projectile.velocity == (1.0, 1.0)
    assert projectile.active is True


def test_state_properties():
    """Test state properties access."""
    state = State()
    
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False
    }
    
    assert state.game_data == expected_data