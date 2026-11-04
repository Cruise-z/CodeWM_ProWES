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
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_collision_initialization():
    """Test that the Collision class can be initialized with default values."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)
    assert collision._collision_threshold == 1.0


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_data = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state.get_state() == expected_data


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_move_method():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    tank.move()  # Should not raise an exception


def test_tank_fire_method():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()  # Should not raise an exception


def test_projectile_move_method():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()  # Should not raise an exception


def test_projectile_interact_method():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()  # Should not raise an exception


def test_collision_detect_method():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_method():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()  # Should not raise an exception


def test_state_get_state_method():
    """Test that the State.get_state() method returns correct data."""
    state = State()
    state_data = state.get_state()
    expected_data = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state_data == expected_data


def test_state_reset_method():
    """Test that the State.reset() method resets the state correctly."""
    state = State()
    # Modify the state
    state.set_state({"score": 100, "health": 50})
    # Reset the state
    state.reset()
    # Check that it's back to default values
    expected_data = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state.get_state() == expected_data


def test_collision_threshold_methods():
    """Test that the Collision threshold setter and getter work correctly."""
    collision = Collision()
    original_threshold = collision.get_collision_threshold()
    assert original_threshold == 1.0
    
    new_threshold = 2.5
    collision.set_collision_threshold(new_threshold)
    assert collision.get_collision_threshold() == new_threshold


def test_state_score_and_health_accessors():
    """Test that the State score and health accessors work correctly."""
    state = State()
    
    # Test initial values
    assert state.get_score() == 0
    assert state.get_health() == 100
    assert state.get_round() == 1
    
    # Modify state
    state.set_state({"score": 50, "health": 75, "round": 2})
    
    # Test modified values
    assert state.get_score() == 50
    assert state.get_health() == 75
    assert state.get_round() == 2


def test_state_winner_setting():
    """Test that the State winner setting works correctly."""
    state = State()
    
    # Set a winner
    state.set_winner("Player1")
    
    # Verify the winner and game over status
    assert state.get_state()["winner"] == "Player1"
    assert state.is_game_over() == True