"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core rules
of the tank battle game work as expected.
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
    
    # Since move() just prints a message, we verify it exists and can be called
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Since fire() just prints a message, we verify it exists and can be called
    try:
        tank.fire()
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile()
    
    # Since move() just prints a message, we verify it exists and can be called
    try:
        projectile.move()
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that the Projectile can interact with environment."""
    projectile = Projectile()
    
    # Since interact() just prints a message, we verify it exists and can be called
    try:
        projectile.interact()
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test that the Collision can detect collisions."""
    collision = Collision()
    
    # Since detect() just prints a message, we verify it exists and can be called
    try:
        collision.detect()
    except Exception as e:
        pytest.fail(f"Collision.detect() raised an exception: {e}")


def test_state_update():
    """Test that the State can update the game state."""
    state = State()
    
    # Since update() just prints a message, we verify it exists and can be called
    try:
        state.update()
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    
    # Since run() calls all the component methods, we verify it executes without error
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_properties():
    """Test that Tank properties work correctly."""
    tank = Tank((10.0, 20.0))
    
    assert tank.position == (10.0, 20.0)
    assert tank.health == 100


def test_projectile_properties():
    """Test that Projectile properties work correctly."""
    projectile = Projectile((5.0, 15.0), (1.0, 2.0))
    
    assert projectile.position == (5.0, 15.0)
    assert projectile.velocity == (1.0, 2.0)
    assert projectile.active is True


def test_state_properties():
    """Test that State properties work correctly."""
    state = State()
    
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    
    assert state.game_data == expected_data


def test_state_reset():
    """Test that State can be reset correctly."""
    state = State()
    
    # Change some state values
    state._game_data["score"] = 100
    state._game_data["round"] = 5
    
    # Reset the state
    state.reset()
    
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    
    assert state.game_data == expected_data