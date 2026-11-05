"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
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
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_collision_detection_with_valid_input():
    """Test collision detection with valid input parameters."""
    collision = Collision()
    
    # Test case where collision occurs
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test case where no collision occurs
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_collision_detection_with_invalid_input():
    """Test collision detection with invalid input parameters."""
    collision = Collision()
    
    # Test with invalid tank position (not a tuple)
    result = collision.detect("invalid", (0.0, 0.0))
    assert result is None
    
    # Test with invalid projectile position (not a tuple)
    result = collision.detect((0.0, 0.0), "invalid")
    assert result is None


def test_state_update_hit_event():
    """Test updating game state with a 'hit' event."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state["health"] == 100
    
    # Apply hit event
    state.update(event="hit", damage=25)
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["health"] == 75


def test_state_update_destroyed_event():
    """Test updating game state with a 'destroyed' event."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    
    # Apply destroyed event
    state.update(event="destroyed")
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 100


def test_state_reset():
    """Test resetting the game state to initial values."""
    state = State()
    
    # Modify state
    state.update(event="hit", damage=50)
    state.update(event="destroyed")
    
    # Verify modification
    modified_state = state.get_state()
    assert modified_state["health"] == 50
    assert modified_state["score"] == 100
    
    # Reset state
    state.reset()
    
    # Verify reset
    reset_state = state.get_state()
    assert reset_state["health"] == 100
    assert reset_state["score"] == 0
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method():
    """Test that the Game.run() method executes without raising exceptions."""
    game = Game()
    
    # This test ensures that the method can be called without errors
    # It doesn't verify the actual behavior since those are stubs
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_tank_move_method():
    """Test that the Tank.move() method can be called without raising exceptions."""
    tank = Tank()
    
    # This test ensures that the method can be called without errors
    # It doesn't verify the actual behavior since it's a stub
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Tank.move() raised an exception")


def test_tank_fire_method():
    """Test that the Tank.fire() method returns expected value."""
    tank = Tank()
    
    result = tank.fire()
    assert result is True


def test_projectile_move_method():
    """Test that the Projectile.move() method can be called without raising exceptions."""
    projectile = Projectile()
    
    # This test ensures that the method can be called without errors
    # It doesn't verify the actual behavior since it's a stub
    try:
        projectile.move()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Projectile.move() raised an exception")


def test_projectile_interact_method():
    """Test that the Projectile.interact() method returns expected value."""
    projectile = Projectile()
    
    result = projectile.interact()
    assert result is True