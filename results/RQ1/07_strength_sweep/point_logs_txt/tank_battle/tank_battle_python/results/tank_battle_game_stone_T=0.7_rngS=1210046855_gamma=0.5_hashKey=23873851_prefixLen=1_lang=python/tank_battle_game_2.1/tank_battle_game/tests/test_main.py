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
    assert tank._position == (0, 0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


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
    assert state._game_over is False
    assert state._scores == {"player_1": 0, "player_2": 0}
    assert state._tank_health == {"player_1": 100, "player_2": 100}
    assert state._round_number == 1


def test_collision_detection():
    """Test the collision detection logic with known inputs."""
    collision = Collision()
    
    # Test case 1: Collision occurs
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.05, 0.05),
        tank_size=(1.0, 1.0),
        projectile_size=(0.1, 0.1)
    )
    assert result is True
    
    # Test case 2: No collision occurs
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.6, 0.6),
        tank_size=(1.0, 1.0),
        projectile_size=(0.1, 0.1)
    )
    assert result is False


def test_state_update_with_collision():
    """Test updating game state when a collision occurs."""
    state = State()
    
    # Update state with a collision event
    state.update(collision_detected=True, player_hit="player_1")
    
    # Verify health was reduced
    assert state._tank_health["player_1"] == 90
    
    # Verify score was incremented
    assert state._scores["player_1"] == 1
    assert state._scores["player_2"] == 1


def test_state_reset():
    """Test resetting the game state to initial values."""
    state = State()
    
    # Modify some state values
    state._game_over = True
    state._scores["player_1"] = 100
    state._tank_health["player_2"] = 50
    state._round_number = 5
    
    # Reset the state
    state.reset()
    
    # Verify all values are reset to defaults
    assert state._game_over is False
    assert state._scores == {"player_1": 0, "player_2": 0}
    assert state._tank_health == {"player_1": 100, "player_2": 100}
    assert state._round_number == 1


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, the method exists and runs without error
    except Exception:
        assert False, "Game.run() method should exist and execute without error"