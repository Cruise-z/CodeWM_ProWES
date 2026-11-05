"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    assert projectile._direction == 0.0
    assert projectile._speed == 1.0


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
    expected_state = {
        "score": 0,
        "health": 100,
        "level": 1,
        "game_over": False,
        "winner": None
    }
    assert state.get_state() == expected_state


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(x=0.0, y=0.0)
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move(distance=1.0)
    
    # Check that position has changed
    assert tank._x > initial_x
    assert tank._y > initial_y


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    result = tank.fire()
    
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, speed=2.0)
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move(distance=1.0)
    
    # Check that position has changed
    assert projectile._x > initial_x
    assert projectile._y > initial_y


def test_projectile_interaction():
    """Test that the Projectile can interact with the environment."""
    projectile = Projectile()
    result = projectile.interact()
    
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that Collision can detect collisions between objects."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    assert collision.detect(tank_pos, proj_pos, collision_threshold=1.0) is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    assert collision.detect(tank_pos, proj_pos, collision_threshold=1.0) is False


def test_game_run_method():
    """Test that the Game's run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_state_updates():
    """Test that State can update game state correctly."""
    state = State()
    
    # Test score update
    state.update("hit_target")
    assert state.get_state()["score"] == 10
    
    # Test health reduction
    state.update("take_damage")
    assert state.get_state()["health"] == 90
    
    # Test level up
    state.update("level_up")
    assert state.get_state()["level"] == 2
    assert state.get_state()["health"] == 110  # Health restored to max 100 + 10
    
    # Test win condition
    state.update("win")
    assert state.get_state()["game_over"] is True
    assert state.get_state()["winner"] == "player"


def test_state_reset():
    """Test that State can be reset to initial values."""
    state = State()
    
    # Modify state
    state.update("hit_target")
    state.update("take_damage")
    
    # Reset state
    state.reset()
    
    # Check that state is back to initial values
    expected_state = {
        "score": 0,
        "health": 100,
        "level": 1,
        "game_over": False,
        "winner": None
    }
    assert state.get_state() == expected_state